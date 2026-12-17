package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.Ballot: ImageVector
    get() {
        if (_Ballot != null) {
            return _Ballot!!
        }
        _Ballot = ImageVector.Builder(
            name = "Ballot",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 9.5f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(0f, 7f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(8f, 4.5f)
                horizontalLineTo(3f)
                verticalLineTo(3f)
                horizontalLineToRelative(18f)
                verticalLineToRelative(18f)
                close()
                moveTo(6f, 11f)
                horizontalLineToRelative(5f)
                verticalLineTo(6f)
                horizontalLineTo(6f)
                verticalLineToRelative(5f)
                close()
                moveToRelative(1f, -4f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(3f)
                horizontalLineTo(7f)
                verticalLineTo(7f)
                close()
                moveTo(6f, 18f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-5f)
                horizontalLineTo(6f)
                verticalLineToRelative(5f)
                close()
                moveToRelative(1f, -4f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(3f)
                horizontalLineTo(7f)
                verticalLineToRelative(-3f)
                close()
            }
        }.build()
        return _Ballot!!
    }

@Suppress("ObjectPropertyName")
private var _Ballot: ImageVector? = null

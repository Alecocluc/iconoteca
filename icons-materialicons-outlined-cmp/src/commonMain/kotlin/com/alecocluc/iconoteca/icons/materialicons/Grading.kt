package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.Grading: ImageVector
    get() {
        if (_Grading != null) {
            return _Grading!!
        }
        _Grading = ImageVector.Builder(
            name = "Grading",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 7f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(2f)
                horizontalLineTo(4f)
                verticalLineTo(7f)
                close()
                moveToRelative(0f, 6f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(-2f)
                horizontalLineTo(4f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(0f, 4f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(-2f)
                horizontalLineTo(4f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(0f, 4f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(-2f)
                horizontalLineTo(4f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(11.41f, -2.83f)
                lineTo(14f, 16.75f)
                lineToRelative(-1.41f, 1.41f)
                lineTo(15.41f, 21f)
                lineTo(20f, 16.42f)
                lineTo(18.58f, 15f)
                lineToRelative(-3.17f, 3.17f)
                close()
                moveTo(4f, 3f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(16f)
                verticalLineTo(3f)
                horizontalLineTo(4f)
                close()
            }
        }.build()
        return _Grading!!
    }

@Suppress("ObjectPropertyName")
private var _Grading: ImageVector? = null

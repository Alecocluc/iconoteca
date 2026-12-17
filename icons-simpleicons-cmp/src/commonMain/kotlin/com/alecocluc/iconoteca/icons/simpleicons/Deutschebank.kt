package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Deutschebank: ImageVector
    get() {
        if (_Deutschebank != null) {
            return _Deutschebank!!
        }
        _Deutschebank = ImageVector.Builder(
            name = "Deutschebank",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.375f, 3.375f)
                verticalLineToRelative(17.25f)
                horizontalLineToRelative(17.25f)
                verticalLineTo(3.375f)
                horizontalLineTo(3.375f)
                close()
                moveTo(0f, 0f)
                horizontalLineToRelative(24f)
                verticalLineToRelative(24f)
                horizontalLineTo(0f)
                verticalLineTo(0f)
                close()
                moveToRelative(5.25f, 18.225f)
                lineToRelative(9.15f, -12.45f)
                horizontalLineToRelative(4.35f)
                lineTo(9.6f, 18.225f)
                horizontalLineTo(5.25f)
                close()
            }
        }.build()
        return _Deutschebank!!
    }

@Suppress("ObjectPropertyName")
private var _Deutschebank: ImageVector? = null

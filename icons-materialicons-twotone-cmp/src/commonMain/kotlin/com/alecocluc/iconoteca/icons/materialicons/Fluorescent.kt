package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Fluorescent: ImageVector
    get() {
        if (_Fluorescent != null) {
            return _Fluorescent!!
        }
        _Fluorescent = ImageVector.Builder(
            name = "Fluorescent",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(7f, 11f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(2f)
                horizontalLineTo(7f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 15f)
                horizontalLineToRelative(14f)
                verticalLineTo(9f)
                horizontalLineTo(5f)
                verticalLineToRelative(6f)
                close()
                moveToRelative(2f, -4f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(2f)
                horizontalLineTo(7f)
                verticalLineToRelative(-2f)
                close()
                moveToRelative(4f, -9f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(6.286f, 4.399f)
                lineToRelative(1.79f, -1.803f)
                lineToRelative(1.42f, 1.41f)
                lineToRelative(-1.79f, 1.802f)
                close()
                moveTo(11f, 19f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(6.29f, -1.29f)
                lineToRelative(1.79f, 1.8f)
                lineToRelative(1.42f, -1.42f)
                lineToRelative(-1.8f, -1.79f)
                close()
                moveTo(3.495f, 6.01f)
                lineToRelative(1.407f, -1.408f)
                lineTo(6.69f, 6.391f)
                lineTo(5.284f, 7.798f)
                close()
                moveToRelative(-0.003f, 12.066f)
                lineToRelative(1.803f, -1.79f)
                lineToRelative(1.409f, 1.42f)
                lineToRelative(-1.803f, 1.79f)
                close()
            }
        }.build()
        return _Fluorescent!!
    }

@Suppress("ObjectPropertyName")
private var _Fluorescent: ImageVector? = null

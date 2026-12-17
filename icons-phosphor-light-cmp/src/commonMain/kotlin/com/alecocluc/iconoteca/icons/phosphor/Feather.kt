package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Feather: ImageVector
    get() {
        if (_Feather != null) {
            return _Feather!!
        }
        _Feather = ImageVector.Builder(
            name = "Feather",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(238f, 80f)
                arcTo(62f, 62f, 0f, false, false, 132.18f, 36.14f)
                lineTo(62.1f, 105.41f)
                arcToRelative(13.94f, 13.94f, 0f, false, false, -4.1f, 9.9f)
                verticalLineToRelative(74.21f)
                lineTo(27.76f, 219.76f)
                arcToRelative(6f, 6f, 0f, true, false, 8.48f, 8.48f)
                lineTo(66.48f, 198f)
                horizontalLineToRelative(74.21f)
                arcToRelative(13.94f, 13.94f, 0f, false, false, 9.9f, -4.1f)
                lineToRelative(0f, 0f)
                lineToRelative(68.83f, -69.63f)
                horizontalLineToRelative(0f)
                lineToRelative(0.39f, -0.4f)
                arcTo(61.6f, 61.6f, 0f, false, false, 238f, 80f)
                close()
                moveTo(140.64f, 44.64f)
                arcToRelative(50f, 50f, 0f, false, true, 72f, 69.36f)
                horizontalLineTo(150.48f)
                lineToRelative(37.76f, -37.76f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, -8.48f)
                lineToRelative(-48f, 48f)
                horizontalLineToRelative(0f)
                lineTo(118f, 129.52f)
                verticalLineTo(67f)
                close()
                moveTo(70f, 115.31f)
                arcToRelative(2f, 2f, 0f, false, true, 0.56f, -1.39f)
                lineToRelative(35.44f, -35f)
                verticalLineToRelative(62.63f)
                lineToRelative(-36f, 36f)
                close()
                moveToRelative(72.09f, 70.11f)
                arcToRelative(2f, 2f, 0f, false, true, -1.4f, 0.58f)
                horizontalLineTo(78.48f)
                lineToRelative(37.76f, -37.75f)
                horizontalLineToRelative(0f)
                lineTo(138.48f, 126f)
                horizontalLineToRelative(62.35f)
                close()
            }
        }.build()
        return _Feather!!
    }

@Suppress("ObjectPropertyName")
private var _Feather: ImageVector? = null

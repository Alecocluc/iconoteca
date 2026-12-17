package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.CloudLightning: ImageVector
    get() {
        if (_CloudLightning != null) {
            return _CloudLightning!!
        }
        _CloudLightning = ImageVector.Builder(
            name = "CloudLightning",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 92f)
                arcToRelative(68f, 68f, 0f, false, true, -68f, 68f)
                horizontalLineTo(76f)
                arcTo(44f, 44f, 0f, true, true, 90.2f, 74.34f)
                verticalLineToRelative(0.11f)
                arcTo(68.06f, 68.06f, 0f, false, true, 224f, 92f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(156f, 16f)
                arcTo(76.2f, 76.2f, 0f, false, false, 84.92f, 64.76f)
                arcTo(53.26f, 53.26f, 0f, false, false, 76f, 64f)
                arcToRelative(52f, 52f, 0f, false, false, 0f, 104f)
                horizontalLineToRelative(37.87f)
                lineTo(97.14f, 195.88f)
                arcTo(8f, 8f, 0f, false, false, 104f, 208f)
                horizontalLineToRelative(25.87f)
                lineToRelative(-16.73f, 27.88f)
                arcToRelative(8f, 8f, 0f, false, false, 13.72f, 8.24f)
                lineToRelative(24f, -40f)
                arcTo(8f, 8f, 0f, false, false, 144f, 192f)
                horizontalLineTo(118.13f)
                lineToRelative(14.4f, -24f)
                horizontalLineTo(156f)
                arcToRelative(76f, 76f, 0f, false, false, 0f, -152f)
                close()
                moveToRelative(0f, 136f)
                horizontalLineTo(76f)
                arcToRelative(36f, 36f, 0f, false, true, 0f, -72f)
                arcToRelative(38.11f, 38.11f, 0f, false, true, 4.78f, 0.31f)
                quadToRelative(-0.56f, 3.57f, -0.77f, 7.23f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0.92f)
                arcTo(60.06f, 60.06f, 0f, true, true, 156f, 152f)
                close()
            }
        }.build()
        return _CloudLightning!!
    }

@Suppress("ObjectPropertyName")
private var _CloudLightning: ImageVector? = null

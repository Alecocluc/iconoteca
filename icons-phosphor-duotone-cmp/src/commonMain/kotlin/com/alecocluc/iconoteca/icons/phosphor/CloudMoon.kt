package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.CloudMoon: ImageVector
    get() {
        if (_CloudMoon != null) {
            return _CloudMoon!!
        }
        _CloudMoon = ImageVector.Builder(
            name = "CloudMoon",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(98.31f, 130.38f)
                close()
                moveTo(94.38f, 17.62f)
                horizontalLineToRelative(0f)
                arcTo(64.06f, 64.06f, 0f, false, true, 17.62f, 94.38f)
                horizontalLineToRelative(0f)
                arcTo(64.12f, 64.12f, 0f, false, false, 55f, 138.93f)
                horizontalLineToRelative(0f)
                arcToRelative(44.08f, 44.08f, 0f, false, true, 43.33f, -8.54f)
                arcToRelative(68.13f, 68.13f, 0f, false, true, 45.47f, -47.32f)
                lineToRelative(0.15f, 0f)
                curveToRelative(0f, -1f, 0.07f, -2f, 0.07f, -3f)
                arcTo(64f, 64f, 0f, false, false, 94.38f, 17.62f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(164f, 72f)
                arcToRelative(76.45f, 76.45f, 0f, false, false, -12.36f, 1f)
                arcTo(71.93f, 71.93f, 0f, false, false, 96.17f, 9.83f)
                arcToRelative(8f, 8f, 0f, false, false, -9.59f, 9.58f)
                arcTo(56.45f, 56.45f, 0f, false, true, 88f, 32f)
                arcTo(56.06f, 56.06f, 0f, false, true, 32f, 88f)
                arcToRelative(56.45f, 56.45f, 0f, false, true, -12.59f, -1.42f)
                arcToRelative(8f, 8f, 0f, false, false, -9.59f, 9.59f)
                arcToRelative(72.22f, 72.22f, 0f, false, false, 32.29f, 45.06f)
                arcTo(52f, 52f, 0f, false, false, 84f, 224f)
                horizontalLineToRelative(80f)
                arcToRelative(76f, 76f, 0f, false, false, 0f, -152f)
                close()
                moveTo(29.37f, 104f)
                curveToRelative(0.87f, 0f, 1.75f, 0f, 2.63f, 0f)
                arcToRelative(72.08f, 72.08f, 0f, false, false, 72f, -72f)
                curveToRelative(0f, -0.89f, 0f, -1.78f, 0f, -2.67f)
                arcToRelative(55.63f, 55.63f, 0f, false, true, 32f, 48f)
                arcToRelative(76.28f, 76.28f, 0f, false, false, -43f, 43.4f)
                arcTo(52f, 52f, 0f, false, false, 54f, 129.59f)
                arcTo(56.22f, 56.22f, 0f, false, true, 29.37f, 104f)
                close()
                moveTo(164f, 208f)
                horizontalLineTo(84f)
                arcToRelative(36f, 36f, 0f, true, true, 4.78f, -71.69f)
                curveToRelative(-0.37f, 2.37f, -0.63f, 4.79f, -0.77f, 7.23f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0.92f)
                arcToRelative(58.91f, 58.91f, 0f, false, true, 1.88f, -11.81f)
                curveToRelative(0f, -0.16f, 0.09f, -0.32f, 0.12f, -0.48f)
                arcTo(60.06f, 60.06f, 0f, true, true, 164f, 208f)
                close()
            }
        }.build()
        return _CloudMoon!!
    }

@Suppress("ObjectPropertyName")
private var _CloudMoon: ImageVector? = null

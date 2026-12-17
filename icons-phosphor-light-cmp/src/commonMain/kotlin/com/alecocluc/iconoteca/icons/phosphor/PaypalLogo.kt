package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.PaypalLogo: ImageVector
    get() {
        if (_PaypalLogo != null) {
            return _PaypalLogo!!
        }
        _PaypalLogo = ImageVector.Builder(
            name = "PaypalLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(218.54f, 94.77f)
                arcTo(53.84f, 53.84f, 0f, false, false, 198f, 78.66f)
                arcTo(54f, 54f, 0f, false, false, 144f, 26f)
                horizontalLineTo(84f)
                arcTo(14f, 14f, 0f, false, false, 70.42f, 36.6f)
                lineToRelative(-36f, 144f)
                arcTo(14f, 14f, 0f, false, false, 48f, 198f)
                horizontalLineTo(78.07f)
                lineToRelative(-3.65f, 14.6f)
                arcTo(14f, 14f, 0f, false, false, 88f, 230f)
                horizontalLineToRelative(31.5f)
                arcToRelative(14f, 14f, 0f, false, false, 13.58f, -10.6f)
                lineToRelative(9f, -35.88f)
                arcTo(2f, 2f, 0f, false, true, 144f, 182f)
                horizontalLineToRelative(32f)
                arcToRelative(54f, 54f, 0f, false, false, 42.56f, -87.23f)
                close()
                moveTo(79.51f, 186f)
                horizontalLineTo(48f)
                arcToRelative(2f, 2f, 0f, false, true, -1.94f, -2.49f)
                lineToRelative(36f, -144f)
                arcTo(2f, 2f, 0f, false, true, 84f, 38f)
                horizontalLineToRelative(60f)
                arcToRelative(42f, 42f, 0f, false, true, 41.69f, 36.87f)
                arcTo(54.57f, 54.57f, 0f, false, false, 176f, 74f)
                horizontalLineTo(120f)
                arcToRelative(14f, 14f, 0f, false, false, -13.59f, 10.6f)
                lineToRelative(-25f, 99.89f)
                arcTo(2f, 2f, 0f, false, true, 79.51f, 186f)
                close()
                moveTo(185.37f, 87.05f)
                curveToRelative(-0.18f, 1f, -0.39f, 2.09f, -0.65f, 3.14f)
                arcTo(41.94f, 41.94f, 0f, false, true, 144f, 122f)
                horizontalLineTo(109.44f)
                lineToRelative(8.62f, -34.48f)
                arcTo(2f, 2f, 0f, false, true, 120f, 86f)
                horizontalLineToRelative(56f)
                arcTo(42.43f, 42.43f, 0f, false, true, 185.37f, 87.05f)
                close()
                moveToRelative(31.35f, 51.14f)
                arcTo(41.94f, 41.94f, 0f, false, true, 176f, 170f)
                horizontalLineTo(144f)
                arcToRelative(14f, 14f, 0f, false, false, -13.58f, 10.6f)
                lineToRelative(-9f, 35.89f)
                arcToRelative(2f, 2f, 0f, false, true, -1.94f, 1.51f)
                horizontalLineTo(88f)
                arcToRelative(2f, 2f, 0f, false, true, -1.94f, -2.49f)
                lineToRelative(20f, -80f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -1.52f)
                horizontalLineToRelative(36f)
                arcToRelative(53.92f, 53.92f, 0f, false, false, 52.38f, -40.9f)
                curveToRelative(0.14f, -0.55f, 0.25f, -1.1f, 0.36f, -1.64f)
                arcToRelative(42.06f, 42.06f, 0f, false, true, 20f, 46.73f)
                close()
            }
        }.build()
        return _PaypalLogo!!
    }

@Suppress("ObjectPropertyName")
private var _PaypalLogo: ImageVector? = null

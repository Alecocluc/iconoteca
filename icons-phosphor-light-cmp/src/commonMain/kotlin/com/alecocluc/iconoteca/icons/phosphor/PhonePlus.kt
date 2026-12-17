package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.PhonePlus: ImageVector
    get() {
        if (_PhonePlus != null) {
            return _PhonePlus!!
        }
        _PhonePlus = ImageVector.Builder(
            name = "PhonePlus",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(221.59f, 160.3f)
                lineToRelative(-47.24f, -21.17f)
                arcToRelative(14f, 14f, 0f, false, false, -13.28f, 1.22f)
                arcToRelative(4.81f, 4.81f, 0f, false, false, -0.56f, 0.42f)
                lineToRelative(-24.69f, 21f)
                arcToRelative(1.88f, 1.88f, 0f, false, true, -1.68f, 0.06f)
                curveToRelative(-15.87f, -7.66f, -32.31f, -24f, -40f, -39.65f)
                arcToRelative(1.89f, 1.89f, 0f, false, true, 0f, -1.67f)
                lineToRelative(21.07f, -25.06f)
                arcToRelative(6.13f, 6.13f, 0f, false, false, 0.42f, -0.58f)
                arcToRelative(14f, 14f, 0f, false, false, 1.12f, -13.27f)
                lineTo(95.73f, 34.49f)
                arcToRelative(14f, 14f, 0f, false, false, -14.56f, -8.38f)
                arcTo(54.25f, 54.25f, 0f, false, false, 34f, 80f)
                curveToRelative(0f, 78.3f, 63.7f, 142f, 142f, 142f)
                arcToRelative(54.25f, 54.25f, 0f, false, false, 53.89f, -47.17f)
                arcTo(14f, 14f, 0f, false, false, 221.59f, 160.3f)
                close()
                moveTo(176f, 210f)
                curveTo(104.32f, 210f, 46f, 151.68f, 46f, 80f)
                arcTo(42.23f, 42.23f, 0f, false, true, 82.67f, 38f)
                horizontalLineToRelative(0.23f)
                arcToRelative(2f, 2f, 0f, false, true, 1.84f, 1.31f)
                lineToRelative(21.1f, 47.11f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, 1.67f)
                lineTo(84.73f, 113.15f)
                arcToRelative(4.73f, 4.73f, 0f, false, false, -0.43f, 0.57f)
                arcToRelative(14f, 14f, 0f, false, false, -0.91f, 13.73f)
                curveToRelative(8.87f, 18.16f, 27.17f, 36.32f, 45.53f, 45.19f)
                arcToRelative(14f, 14f, 0f, false, false, 13.77f, -1f)
                curveToRelative(0.19f, -0.13f, 0.38f, -0.27f, 0.56f, -0.42f)
                lineToRelative(24.68f, -21f)
                arcToRelative(1.92f, 1.92f, 0f, false, true, 1.6f, -0.1f)
                lineToRelative(47.25f, 21.17f)
                arcToRelative(2f, 2f, 0f, false, true, 1.21f, 2f)
                arcTo(42.24f, 42.24f, 0f, false, true, 176f, 210f)
                close()
                moveTo(146f, 72f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, -6f)
                horizontalLineToRelative(26f)
                verticalLineTo(40f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineTo(66f)
                horizontalLineToRelative(26f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(190f)
                verticalLineToRelative(26f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(78f)
                horizontalLineTo(152f)
                arcTo(6f, 6f, 0f, false, true, 146f, 72f)
                close()
            }
        }.build()
        return _PhonePlus!!
    }

@Suppress("ObjectPropertyName")
private var _PhonePlus: ImageVector? = null

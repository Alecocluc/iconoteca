package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.BaseballCap: ImageVector
    get() {
        if (_BaseballCap != null) {
            return _BaseballCap!!
        }
        _BaseballCap = ImageVector.Builder(
            name = "BaseballCap",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 20f)
                arcTo(108.12f, 108.12f, 0f, false, false, 20f, 128f)
                verticalLineToRelative(56f)
                arcToRelative(27.86f, 27.86f, 0f, false, false, 15.26f, 24.93f)
                arcToRelative(28f, 28f, 0f, false, false, 29.28f, -2.34f)
                curveTo(76.2f, 198.11f, 96.68f, 188f, 128f, 188f)
                reflectiveCurveToRelative(51.8f, 10.1f, 63.46f, 18.58f)
                arcTo(28f, 28f, 0f, false, false, 236f, 184f)
                verticalLineTo(128f)
                arcTo(108.12f, 108.12f, 0f, false, false, 128f, 20f)
                close()
                moveToRelative(84f, 108f)
                verticalLineToRelative(1.87f)
                arcToRelative(170f, 170f, 0f, false, false, -33.29f, -14.3f)
                arcToRelative(170.81f, 170.81f, 0f, false, false, -23.45f, -67f)
                arcTo(84.14f, 84.14f, 0f, false, true, 212f, 128f)
                close()
                moveToRelative(-58.46f, -18.12f)
                arcToRelative(174.42f, 174.42f, 0f, false, false, -51.08f, 0f)
                arcTo(150f, 150f, 0f, false, true, 128f, 50.94f)
                arcTo(150.07f, 150.07f, 0f, false, true, 153.54f, 109.88f)
                close()
                moveToRelative(-52.8f, -61.31f)
                arcToRelative(170.81f, 170.81f, 0f, false, false, -23.45f, 67f)
                arcTo(170f, 170f, 0f, false, false, 44f, 129.87f)
                verticalLineTo(128f)
                arcTo(84.14f, 84.14f, 0f, false, true, 100.74f, 48.57f)
                close()
                moveToRelative(109.11f, 139f)
                arcToRelative(4f, 4f, 0f, false, true, -4.28f, -0.36f)
                curveTo(191f, 176.61f, 165.77f, 164f, 128f, 164f)
                reflectiveCurveToRelative(-63f, 12.61f, -77.57f, 23.18f)
                arcToRelative(4f, 4f, 0f, false, true, -4.28f, 0.36f)
                arcTo(3.76f, 3.76f, 0f, false, true, 44f, 184f)
                verticalLineTo(158.14f)
                arcToRelative(148f, 148f, 0f, false, true, 168f, 0f)
                verticalLineTo(184f)
                arcTo(3.76f, 3.76f, 0f, false, true, 209.85f, 187.54f)
                close()
            }
        }.build()
        return _BaseballCap!!
    }

@Suppress("ObjectPropertyName")
private var _BaseballCap: ImageVector? = null

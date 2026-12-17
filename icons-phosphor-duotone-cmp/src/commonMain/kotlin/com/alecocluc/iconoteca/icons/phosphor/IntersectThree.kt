package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.IntersectThree: ImageVector
    get() {
        if (_IntersectThree != null) {
            return _IntersectThree!!
        }
        _IntersectThree = ImageVector.Builder(
            name = "IntersectThree",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(104.64f, 147.28f)
                arcToRelative(60f, 60f, 0f, false, true, -36f, -46.56f)
                arcTo(60.06f, 60.06f, 0f, false, true, 128f, 108f)
                arcTo(59.94f, 59.94f, 0f, false, false, 104.64f, 147.28f)
                close()
                moveToRelative(0f, 0f)
                arcTo(60f, 60f, 0f, false, false, 128f, 204f)
                arcToRelative(60f, 60f, 0f, false, false, 23.36f, -56.72f)
                arcToRelative(60.17f, 60.17f, 0f, false, true, -46.72f, 0f)
                close()
                moveToRelative(82.72f, -46.56f)
                arcTo(60.06f, 60.06f, 0f, false, false, 128f, 108f)
                arcToRelative(59.94f, 59.94f, 0f, false, true, 23.36f, 39.28f)
                arcTo(60f, 60f, 0f, false, false, 187.36f, 100.72f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(195.88f, 96f)
                curveToRelative(0.07f, -1.31f, 0.12f, -2.63f, 0.12f, -4f)
                arcTo(68f, 68f, 0f, false, false, 60f, 92f)
                curveToRelative(0f, 1.33f, 0f, 2.65f, 0.12f, 4f)
                arcTo(68f, 68f, 0f, true, false, 128f, 213.65f)
                arcTo(68f, 68f, 0f, true, false, 195.88f, 96f)
                close()
                moveTo(128f, 193.47f)
                arcToRelative(51.89f, 51.89f, 0f, false, true, -16f, -35.38f)
                arcToRelative(67.55f, 67.55f, 0f, false, false, 31.9f, 0f)
                arcTo(51.89f, 51.89f, 0f, false, true, 128f, 193.47f)
                close()
                moveTo(128f, 144f)
                arcToRelative(51.93f, 51.93f, 0f, false, true, -14.08f, -1.95f)
                arcTo(52.06f, 52.06f, 0f, false, true, 128f, 118.53f)
                arcToRelative(52.06f, 52.06f, 0f, false, true, 14.08f, 23.52f)
                arcTo(51.93f, 51.93f, 0f, false, true, 128f, 144f)
                close()
                moveToRelative(-28.77f, -8.71f)
                arcTo(52.19f, 52.19f, 0f, false, true, 77.92f, 106f)
                arcToRelative(51.88f, 51.88f, 0f, false, true, 36.79f, 3.28f)
                arcTo(68.17f, 68.17f, 0f, false, false, 99.23f, 135.29f)
                close()
                moveToRelative(42.06f, -26.06f)
                arcTo(51.88f, 51.88f, 0f, false, true, 178.08f, 106f)
                arcToRelative(52.19f, 52.19f, 0f, false, true, -21.31f, 29.34f)
                arcTo(68.17f, 68.17f, 0f, false, false, 141.29f, 109.23f)
                close()
                moveTo(128f, 40f)
                arcTo(52.06f, 52.06f, 0f, false, true, 180f, 89.91f)
                arcTo(67.72f, 67.72f, 0f, false, false, 128f, 98.35f)
                arcToRelative(67.72f, 67.72f, 0f, false, false, -51.95f, -8.44f)
                arcTo(52.06f, 52.06f, 0f, false, true, 128f, 40f)
                close()
                moveTo(40f, 156f)
                arcToRelative(52f, 52f, 0f, false, true, 23.23f, -43.29f)
                arcTo(68.36f, 68.36f, 0f, false, false, 96.12f, 152f)
                curveToRelative(-0.07f, 1.31f, -0.12f, 2.63f, -0.12f, 4f)
                arcToRelative(67.74f, 67.74f, 0f, false, false, 18.71f, 46.77f)
                arcTo(52f, 52f, 0f, false, true, 40f, 156f)
                close()
                moveToRelative(124f, 52f)
                arcToRelative(51.65f, 51.65f, 0f, false, true, -22.71f, -5.23f)
                arcTo(67.74f, 67.74f, 0f, false, false, 160f, 156f)
                curveToRelative(0f, -1.33f, -0.05f, -2.65f, -0.12f, -4f)
                arcToRelative(68.36f, 68.36f, 0f, false, false, 32.89f, -39.33f)
                arcTo(52f, 52f, 0f, false, true, 164f, 208f)
                close()
            }
        }.build()
        return _IntersectThree!!
    }

@Suppress("ObjectPropertyName")
private var _IntersectThree: ImageVector? = null

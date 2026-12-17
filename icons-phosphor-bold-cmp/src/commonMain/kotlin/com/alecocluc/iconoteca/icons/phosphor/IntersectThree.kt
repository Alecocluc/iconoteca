package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.IntersectThree: ImageVector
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
            ) {
                moveTo(200f, 93.66f)
                curveToRelative(0f, -0.55f, 0f, -1.1f, 0f, -1.66f)
                arcTo(72f, 72f, 0f, false, false, 56f, 92f)
                curveToRelative(0f, 0.56f, 0f, 1.11f, 0f, 1.66f)
                arcToRelative(72f, 72f, 0f, true, false, 72f, 124.65f)
                arcTo(72f, 72f, 0f, true, false, 200f, 93.66f)
                close()
                moveToRelative(-41.28f, 35.22f)
                arcTo(71.73f, 71.73f, 0f, false, false, 148f, 110.77f)
                arcToRelative(47.69f, 47.69f, 0f, false, true, 25f, -1.92f)
                arcTo(48.21f, 48.21f, 0f, false, true, 158.68f, 128.88f)
                close()
                moveTo(128f, 187.7f)
                arcToRelative(47.81f, 47.81f, 0f, false, true, -11.47f, -24.62f)
                arcToRelative(72f, 72f, 0f, false, false, 22.94f, 0f)
                arcTo(47.81f, 47.81f, 0f, false, true, 128f, 187.7f)
                close()
                moveTo(83.06f, 108.85f)
                arcToRelative(47.69f, 47.69f, 0f, false, true, 25f, 1.92f)
                arcToRelative(71.73f, 71.73f, 0f, false, false, -10.72f, 18.11f)
                arcTo(48.21f, 48.21f, 0f, false, true, 83.06f, 108.85f)
                close()
                moveTo(128f, 140f)
                arcToRelative(47.88f, 47.88f, 0f, false, true, -8.94f, -0.85f)
                arcTo(48f, 48f, 0f, false, true, 128f, 124.3f)
                arcToRelative(48f, 48f, 0f, false, true, 8.94f, 14.85f)
                arcTo(47.88f, 47.88f, 0f, false, true, 128f, 140f)
                close()
                moveToRelative(0f, -96f)
                arcToRelative(48.07f, 48.07f, 0f, false, true, 47.47f, 40.92f)
                arcTo(71.77f, 71.77f, 0f, false, false, 128f, 93.69f)
                arcToRelative(71.77f, 71.77f, 0f, false, false, -47.47f, -8.77f)
                arcTo(48.07f, 48.07f, 0f, false, true, 128f, 44f)
                close()
                moveTo(44f, 156f)
                arcToRelative(47.89f, 47.89f, 0f, false, true, 17.32f, -36.88f)
                arcTo(72.45f, 72.45f, 0f, false, false, 92f, 154.34f)
                curveToRelative(0f, 0.55f, 0f, 1.1f, 0f, 1.66f)
                arcToRelative(71.64f, 71.64f, 0f, false, false, 16f, 45.23f)
                arcTo(48f, 48f, 0f, false, true, 44f, 156f)
                close()
                moveToRelative(120f, 48f)
                arcToRelative(47.67f, 47.67f, 0f, false, true, -16f, -2.77f)
                arcTo(71.64f, 71.64f, 0f, false, false, 164f, 156f)
                curveToRelative(0f, -0.56f, 0f, -1.11f, 0f, -1.66f)
                arcToRelative(72.45f, 72.45f, 0f, false, false, 30.72f, -35.22f)
                arcTo(48f, 48f, 0f, false, true, 164f, 204f)
                close()
            }
        }.build()
        return _IntersectThree!!
    }

@Suppress("ObjectPropertyName")
private var _IntersectThree: ImageVector? = null

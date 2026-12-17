package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.UserCircleGear: ImageVector
    get() {
        if (_UserCircleGear != null) {
            return _UserCircleGear!!
        }
        _UserCircleGear = ImageVector.Builder(
            name = "UserCircleGear",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(226.25f, 66.54f)
                lineTo(219f, 62.33f)
                arcToRelative(19.78f, 19.78f, 0f, false, false, 0f, -12.66f)
                lineToRelative(7.29f, -4.21f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -6.92f)
                lineToRelative(-7.31f, 4.21f)
                arcTo(20f, 20f, 0f, false, false, 204f, 36.4f)
                verticalLineTo(28f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineToRelative(8.4f)
                arcToRelative(20f, 20f, 0f, false, false, -10.94f, 6.35f)
                lineToRelative(-7.31f, -4.21f)
                arcToRelative(4f, 4f, 0f, true, false, -4f, 6.92f)
                lineTo(181f, 49.67f)
                arcToRelative(19.78f, 19.78f, 0f, false, false, 0f, 12.66f)
                lineToRelative(-7.29f, 4.21f)
                arcToRelative(4f, 4f, 0f, false, false, 2f, 7.46f)
                arcToRelative(3.92f, 3.92f, 0f, false, false, 2f, -0.54f)
                lineToRelative(7.31f, -4.21f)
                arcTo(20f, 20f, 0f, false, false, 196f, 75.6f)
                verticalLineTo(84f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(75.6f)
                arcToRelative(20f, 20f, 0f, false, false, 10.94f, -6.35f)
                lineToRelative(7.31f, 4.21f)
                arcToRelative(3.92f, 3.92f, 0f, false, false, 2f, 0.54f)
                arcToRelative(4f, 4f, 0f, false, false, 2f, -7.46f)
                close()
                moveTo(200f, 68f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 200f, 68f)
                close()
                moveToRelative(22f, 40.06f)
                arcToRelative(4f, 4f, 0f, false, false, -3.28f, 4.6f)
                arcTo(93.58f, 93.58f, 0f, false, true, 220f, 128f)
                arcToRelative(91.69f, 91.69f, 0f, false, true, -26.83f, 64.87f)
                arcToRelative(75.61f, 75.61f, 0f, false, false, -44.51f, -34f)
                arcToRelative(44f, 44f, 0f, true, false, -41.32f, 0f)
                arcToRelative(75.61f, 75.61f, 0f, false, false, -44.51f, 34f)
                arcTo(92f, 92f, 0f, false, true, 128f, 36f)
                arcToRelative(93.4f, 93.4f, 0f, false, true, 15.34f, 1.27f)
                arcToRelative(4f, 4f, 0f, false, false, 1.32f, -7.89f)
                arcToRelative(99.89f, 99.89f, 0f, true, false, 82f, 82f)
                arcTo(4f, 4f, 0f, false, false, 222f, 108.06f)
                close()
                moveTo(92f, 120f)
                arcToRelative(36f, 36f, 0f, true, true, 36f, 36f)
                arcTo(36f, 36f, 0f, false, true, 92f, 120f)
                close()
                moveTo(68.87f, 198.42f)
                arcToRelative(68f, 68f, 0f, false, true, 118.27f, 0f)
                arcToRelative(91.81f, 91.81f, 0f, false, true, -118.27f, 0f)
                close()
            }
        }.build()
        return _UserCircleGear!!
    }

@Suppress("ObjectPropertyName")
private var _UserCircleGear: ImageVector? = null

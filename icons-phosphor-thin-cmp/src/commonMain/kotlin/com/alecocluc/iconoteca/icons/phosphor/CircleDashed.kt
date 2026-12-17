package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.CircleDashed: ImageVector
    get() {
        if (_CircleDashed != null) {
            return _CircleDashed!!
        }
        _CircleDashed = ImageVector.Builder(
            name = "CircleDashed",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(155.87f, 36.06f)
                arcToRelative(4f, 4f, 0f, false, true, -3.87f, 3f)
                arcToRelative(4.29f, 4.29f, 0f, false, true, -1f, -0.13f)
                arcToRelative(92f, 92f, 0f, false, false, -46f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, -2f, -7.74f)
                arcToRelative(100.09f, 100.09f, 0f, false, true, 50f, 0f)
                arcTo(4f, 4f, 0f, false, true, 155.87f, 36.06f)
                close()
                moveTo(56.65f, 57.94f)
                arcToRelative(100.18f, 100.18f, 0f, false, false, -25f, 43.29f)
                arcToRelative(4f, 4f, 0f, false, false, 7.71f, 2.14f)
                arcToRelative(92.06f, 92.06f, 0f, false, true, 23f, -39.82f)
                arcToRelative(4f, 4f, 0f, true, false, -5.7f, -5.61f)
                close()
                moveTo(39.36f, 152.62f)
                arcToRelative(4f, 4f, 0f, false, false, -7.71f, 2.14f)
                arcToRelative(100.08f, 100.08f, 0f, false, false, 25f, 43.31f)
                arcToRelative(4f, 4f, 0f, true, false, 5.71f, -5.61f)
                arcTo(91.91f, 91.91f, 0f, false, true, 39.36f, 152.62f)
                close()
                moveTo(151f, 217.09f)
                arcToRelative(92f, 92f, 0f, false, true, -46f, 0f)
                arcToRelative(4f, 4f, 0f, false, false, -2f, 7.75f)
                arcToRelative(100f, 100f, 0f, false, false, 50f, 0f)
                arcToRelative(4f, 4f, 0f, true, false, -2f, -7.74f)
                close()
                moveToRelative(70.58f, -67.25f)
                arcToRelative(4f, 4f, 0f, false, false, -4.92f, 2.79f)
                arcToRelative(92.12f, 92.12f, 0f, false, true, -23f, 39.82f)
                arcToRelative(4f, 4f, 0f, true, false, 5.7f, 5.61f)
                arcToRelative(100.18f, 100.18f, 0f, false, false, 25f, -43.29f)
                arcTo(4f, 4f, 0f, false, false, 221.58f, 149.84f)
                close()
                moveToRelative(-4.94f, -46.46f)
                arcToRelative(4f, 4f, 0f, false, false, 7.71f, -2.14f)
                arcToRelative(100.08f, 100.08f, 0f, false, false, -25f, -43.31f)
                arcToRelative(4f, 4f, 0f, true, false, -5.71f, 5.61f)
                arcTo(91.91f, 91.91f, 0f, false, true, 216.64f, 103.38f)
                close()
            }
        }.build()
        return _CircleDashed!!
    }

@Suppress("ObjectPropertyName")
private var _CircleDashed: ImageVector? = null

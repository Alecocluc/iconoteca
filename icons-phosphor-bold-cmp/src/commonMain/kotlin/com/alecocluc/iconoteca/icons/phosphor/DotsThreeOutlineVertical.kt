package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.DotsThreeOutlineVertical: ImageVector
    get() {
        if (_DotsThreeOutlineVertical != null) {
            return _DotsThreeOutlineVertical!!
        }
        _DotsThreeOutlineVertical = ImageVector.Builder(
            name = "DotsThreeOutlineVertical",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 96f)
                arcToRelative(32f, 32f, 0f, true, false, 32f, 32f)
                arcTo(32f, 32f, 0f, false, false, 128f, 96f)
                close()
                moveToRelative(0f, 40f)
                arcToRelative(8f, 8f, 0f, true, true, 8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 128f, 136f)
                close()
                moveToRelative(0f, -56f)
                arcTo(32f, 32f, 0f, true, false, 96f, 48f)
                arcTo(32f, 32f, 0f, false, false, 128f, 80f)
                close()
                moveToRelative(0f, -40f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, 8f)
                arcTo(8f, 8f, 0f, false, true, 128f, 40f)
                close()
                moveToRelative(0f, 136f)
                arcToRelative(32f, 32f, 0f, true, false, 32f, 32f)
                arcTo(32f, 32f, 0f, false, false, 128f, 176f)
                close()
                moveToRelative(0f, 40f)
                arcToRelative(8f, 8f, 0f, true, true, 8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 128f, 216f)
                close()
            }
        }.build()
        return _DotsThreeOutlineVertical!!
    }

@Suppress("ObjectPropertyName")
private var _DotsThreeOutlineVertical: ImageVector? = null

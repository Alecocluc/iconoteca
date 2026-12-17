package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.DotsThreeOutlineVertical: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(152f, 128f)
                arcToRelative(24f, 24f, 0f, true, true, -24f, -24f)
                arcTo(24f, 24f, 0f, false, true, 152f, 128f)
                close()
                moveTo(128f, 72f)
                arcToRelative(24f, 24f, 0f, true, false, -24f, -24f)
                arcTo(24f, 24f, 0f, false, false, 128f, 72f)
                close()
                moveToRelative(0f, 112f)
                arcToRelative(24f, 24f, 0f, true, false, 24f, 24f)
                arcTo(24f, 24f, 0f, false, false, 128f, 184f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 96f)
                arcToRelative(32f, 32f, 0f, true, false, 32f, 32f)
                arcTo(32f, 32f, 0f, false, false, 128f, 96f)
                close()
                moveToRelative(0f, 48f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 128f, 144f)
                close()
                moveToRelative(0f, -64f)
                arcTo(32f, 32f, 0f, true, false, 96f, 48f)
                arcTo(32f, 32f, 0f, false, false, 128f, 80f)
                close()
                moveToRelative(0f, -48f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, 16f)
                arcTo(16f, 16f, 0f, false, true, 128f, 32f)
                close()
                moveToRelative(0f, 144f)
                arcToRelative(32f, 32f, 0f, true, false, 32f, 32f)
                arcTo(32f, 32f, 0f, false, false, 128f, 176f)
                close()
                moveToRelative(0f, 48f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 128f, 224f)
                close()
            }
        }.build()
        return _DotsThreeOutlineVertical!!
    }

@Suppress("ObjectPropertyName")
private var _DotsThreeOutlineVertical: ImageVector? = null

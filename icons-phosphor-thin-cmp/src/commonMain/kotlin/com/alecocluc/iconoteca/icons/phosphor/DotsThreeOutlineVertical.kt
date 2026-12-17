package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.DotsThreeOutlineVertical: ImageVector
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
                moveTo(128f, 100f)
                arcToRelative(28f, 28f, 0f, true, false, 28f, 28f)
                arcTo(28f, 28f, 0f, false, false, 128f, 100f)
                close()
                moveToRelative(0f, 48f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, -20f)
                arcTo(20f, 20f, 0f, false, true, 128f, 148f)
                close()
                moveToRelative(0f, -72f)
                arcToRelative(28f, 28f, 0f, true, false, -28f, -28f)
                arcTo(28f, 28f, 0f, false, false, 128f, 76f)
                close()
                moveToRelative(0f, -48f)
                arcToRelative(20f, 20f, 0f, true, true, -20f, 20f)
                arcTo(20f, 20f, 0f, false, true, 128f, 28f)
                close()
                moveToRelative(0f, 152f)
                arcToRelative(28f, 28f, 0f, true, false, 28f, 28f)
                arcTo(28f, 28f, 0f, false, false, 128f, 180f)
                close()
                moveToRelative(0f, 48f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, -20f)
                arcTo(20f, 20f, 0f, false, true, 128f, 228f)
                close()
            }
        }.build()
        return _DotsThreeOutlineVertical!!
    }

@Suppress("ObjectPropertyName")
private var _DotsThreeOutlineVertical: ImageVector? = null

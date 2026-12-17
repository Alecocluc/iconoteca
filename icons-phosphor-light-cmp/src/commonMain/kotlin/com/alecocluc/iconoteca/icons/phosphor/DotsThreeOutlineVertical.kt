package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.DotsThreeOutlineVertical: ImageVector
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
                moveTo(128f, 98f)
                arcToRelative(30f, 30f, 0f, true, false, 30f, 30f)
                arcTo(30f, 30f, 0f, false, false, 128f, 98f)
                close()
                moveToRelative(0f, 48f)
                arcToRelative(18f, 18f, 0f, true, true, 18f, -18f)
                arcTo(18f, 18f, 0f, false, true, 128f, 146f)
                close()
                moveToRelative(0f, -68f)
                arcTo(30f, 30f, 0f, true, false, 98f, 48f)
                arcTo(30f, 30f, 0f, false, false, 128f, 78f)
                close()
                moveToRelative(0f, -48f)
                arcToRelative(18f, 18f, 0f, true, true, -18f, 18f)
                arcTo(18f, 18f, 0f, false, true, 128f, 30f)
                close()
                moveToRelative(0f, 148f)
                arcToRelative(30f, 30f, 0f, true, false, 30f, 30f)
                arcTo(30f, 30f, 0f, false, false, 128f, 178f)
                close()
                moveToRelative(0f, 48f)
                arcToRelative(18f, 18f, 0f, true, true, 18f, -18f)
                arcTo(18f, 18f, 0f, false, true, 128f, 226f)
                close()
            }
        }.build()
        return _DotsThreeOutlineVertical!!
    }

@Suppress("ObjectPropertyName")
private var _DotsThreeOutlineVertical: ImageVector? = null

package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.DotsThreeOutline: ImageVector
    get() {
        if (_DotsThreeOutline != null) {
            return _DotsThreeOutline!!
        }
        _DotsThreeOutline = ImageVector.Builder(
            name = "DotsThreeOutline",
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
                moveTo(48f, 98f)
                arcToRelative(30f, 30f, 0f, true, false, 30f, 30f)
                arcTo(30f, 30f, 0f, false, false, 48f, 98f)
                close()
                moveToRelative(0f, 48f)
                arcToRelative(18f, 18f, 0f, true, true, 18f, -18f)
                arcTo(18f, 18f, 0f, false, true, 48f, 146f)
                close()
                moveTo(208f, 98f)
                arcToRelative(30f, 30f, 0f, true, false, 30f, 30f)
                arcTo(30f, 30f, 0f, false, false, 208f, 98f)
                close()
                moveToRelative(0f, 48f)
                arcToRelative(18f, 18f, 0f, true, true, 18f, -18f)
                arcTo(18f, 18f, 0f, false, true, 208f, 146f)
                close()
            }
        }.build()
        return _DotsThreeOutline!!
    }

@Suppress("ObjectPropertyName")
private var _DotsThreeOutline: ImageVector? = null

package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.DotsThreeOutline: ImageVector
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
                moveTo(156f, 128f)
                arcToRelative(28f, 28f, 0f, true, true, -28f, -28f)
                arcTo(28f, 28f, 0f, false, true, 156f, 128f)
                close()
                moveTo(48f, 100f)
                arcToRelative(28f, 28f, 0f, true, false, 28f, 28f)
                arcTo(28f, 28f, 0f, false, false, 48f, 100f)
                close()
                moveToRelative(160f, 0f)
                arcToRelative(28f, 28f, 0f, true, false, 28f, 28f)
                arcTo(28f, 28f, 0f, false, false, 208f, 100f)
                close()
            }
        }.build()
        return _DotsThreeOutline!!
    }

@Suppress("ObjectPropertyName")
private var _DotsThreeOutline: ImageVector? = null

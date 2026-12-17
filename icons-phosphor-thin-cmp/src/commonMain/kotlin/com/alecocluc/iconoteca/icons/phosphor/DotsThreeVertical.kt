package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.DotsThreeVertical: ImageVector
    get() {
        if (_DotsThreeVertical != null) {
            return _DotsThreeVertical!!
        }
        _DotsThreeVertical = ImageVector.Builder(
            name = "DotsThreeVertical",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 60f)
                arcToRelative(8f, 8f, 0f, true, true, 8f, 8f)
                arcTo(8f, 8f, 0f, false, true, 120f, 60f)
                close()
                moveToRelative(8f, 60f)
                arcToRelative(8f, 8f, 0f, true, false, 8f, 8f)
                arcTo(8f, 8f, 0f, false, false, 128f, 120f)
                close()
                moveToRelative(0f, 68f)
                arcToRelative(8f, 8f, 0f, true, false, 8f, 8f)
                arcTo(8f, 8f, 0f, false, false, 128f, 188f)
                close()
            }
        }.build()
        return _DotsThreeVertical!!
    }

@Suppress("ObjectPropertyName")
private var _DotsThreeVertical: ImageVector? = null

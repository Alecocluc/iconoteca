package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.DotsThreeCircleVertical: ImageVector
    get() {
        if (_DotsThreeCircleVertical != null) {
            return _DotsThreeCircleVertical!!
        }
        _DotsThreeCircleVertical = ImageVector.Builder(
            name = "DotsThreeCircleVertical",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 128f)
                arcTo(104f, 104f, 0f, true, false, 128f, 232f)
                arcTo(104.13f, 104.13f, 0f, false, false, 232f, 128f)
                close()
                moveTo(116f, 84f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, 12f)
                arcTo(12f, 12f, 0f, false, true, 116f, 84f)
                close()
                moveToRelative(0f, 44f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, 12f)
                arcTo(12f, 12f, 0f, false, true, 116f, 128f)
                close()
                moveToRelative(0f, 44f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, 12f)
                arcTo(12f, 12f, 0f, false, true, 116f, 172f)
                close()
            }
        }.build()
        return _DotsThreeCircleVertical!!
    }

@Suppress("ObjectPropertyName")
private var _DotsThreeCircleVertical: ImageVector? = null

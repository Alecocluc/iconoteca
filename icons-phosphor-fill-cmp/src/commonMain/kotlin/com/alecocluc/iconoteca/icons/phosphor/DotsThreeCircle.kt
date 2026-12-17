package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.DotsThreeCircle: ImageVector
    get() {
        if (_DotsThreeCircle != null) {
            return _DotsThreeCircle!!
        }
        _DotsThreeCircle = ImageVector.Builder(
            name = "DotsThreeCircle",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 24f)
                arcTo(104f, 104f, 0f, true, false, 232f, 128f)
                arcTo(104.13f, 104.13f, 0f, false, false, 128f, 24f)
                close()
                moveTo(84f, 140f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 84f, 140f)
                close()
                moveToRelative(44f, 0f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 128f, 140f)
                close()
                moveToRelative(44f, 0f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 172f, 140f)
                close()
            }
        }.build()
        return _DotsThreeCircle!!
    }

@Suppress("ObjectPropertyName")
private var _DotsThreeCircle: ImageVector? = null

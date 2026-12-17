package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.DotsNine: ImageVector
    get() {
        if (_DotsNine != null) {
            return _DotsNine!!
        }
        _DotsNine = ImageVector.Builder(
            name = "DotsNine",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(70f, 60f)
                arcTo(10f, 10f, 0f, true, true, 60f, 50f)
                arcTo(10f, 10f, 0f, false, true, 70f, 60f)
                close()
                moveToRelative(58f, -10f)
                arcToRelative(10f, 10f, 0f, true, false, 10f, 10f)
                arcTo(10f, 10f, 0f, false, false, 128f, 50f)
                close()
                moveToRelative(68f, 20f)
                arcToRelative(10f, 10f, 0f, true, false, -10f, -10f)
                arcTo(10f, 10f, 0f, false, false, 196f, 70f)
                close()
                moveTo(60f, 118f)
                arcToRelative(10f, 10f, 0f, true, false, 10f, 10f)
                arcTo(10f, 10f, 0f, false, false, 60f, 118f)
                close()
                moveToRelative(68f, 0f)
                arcToRelative(10f, 10f, 0f, true, false, 10f, 10f)
                arcTo(10f, 10f, 0f, false, false, 128f, 118f)
                close()
                moveToRelative(68f, 0f)
                arcToRelative(10f, 10f, 0f, true, false, 10f, 10f)
                arcTo(10f, 10f, 0f, false, false, 196f, 118f)
                close()
                moveTo(60f, 186f)
                arcToRelative(10f, 10f, 0f, true, false, 10f, 10f)
                arcTo(10f, 10f, 0f, false, false, 60f, 186f)
                close()
                moveToRelative(68f, 0f)
                arcToRelative(10f, 10f, 0f, true, false, 10f, 10f)
                arcTo(10f, 10f, 0f, false, false, 128f, 186f)
                close()
                moveToRelative(68f, 0f)
                arcToRelative(10f, 10f, 0f, true, false, 10f, 10f)
                arcTo(10f, 10f, 0f, false, false, 196f, 186f)
                close()
            }
        }.build()
        return _DotsNine!!
    }

@Suppress("ObjectPropertyName")
private var _DotsNine: ImageVector? = null

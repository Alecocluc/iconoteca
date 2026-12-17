package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.DotsNine: ImageVector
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
                moveTo(68f, 60f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 68f, 60f)
                close()
                moveToRelative(60f, -8f)
                arcToRelative(8f, 8f, 0f, true, false, 8f, 8f)
                arcTo(8f, 8f, 0f, false, false, 128f, 52f)
                close()
                moveToRelative(68f, 16f)
                arcToRelative(8f, 8f, 0f, true, false, -8f, -8f)
                arcTo(8f, 8f, 0f, false, false, 196f, 68f)
                close()
                moveTo(60f, 120f)
                arcToRelative(8f, 8f, 0f, true, false, 8f, 8f)
                arcTo(8f, 8f, 0f, false, false, 60f, 120f)
                close()
                moveToRelative(68f, 0f)
                arcToRelative(8f, 8f, 0f, true, false, 8f, 8f)
                arcTo(8f, 8f, 0f, false, false, 128f, 120f)
                close()
                moveToRelative(68f, 0f)
                arcToRelative(8f, 8f, 0f, true, false, 8f, 8f)
                arcTo(8f, 8f, 0f, false, false, 196f, 120f)
                close()
                moveTo(60f, 188f)
                arcToRelative(8f, 8f, 0f, true, false, 8f, 8f)
                arcTo(8f, 8f, 0f, false, false, 60f, 188f)
                close()
                moveToRelative(68f, 0f)
                arcToRelative(8f, 8f, 0f, true, false, 8f, 8f)
                arcTo(8f, 8f, 0f, false, false, 128f, 188f)
                close()
                moveToRelative(68f, 0f)
                arcToRelative(8f, 8f, 0f, true, false, 8f, 8f)
                arcTo(8f, 8f, 0f, false, false, 196f, 188f)
                close()
            }
        }.build()
        return _DotsNine!!
    }

@Suppress("ObjectPropertyName")
private var _DotsNine: ImageVector? = null

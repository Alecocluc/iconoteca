package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.DotsNine: ImageVector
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
                moveTo(72f, 60f)
                arcTo(12f, 12f, 0f, true, true, 60f, 48f)
                arcTo(12f, 12f, 0f, false, true, 72f, 60f)
                close()
                moveToRelative(56f, -12f)
                arcToRelative(12f, 12f, 0f, true, false, 12f, 12f)
                arcTo(12f, 12f, 0f, false, false, 128f, 48f)
                close()
                moveToRelative(68f, 24f)
                arcToRelative(12f, 12f, 0f, true, false, -12f, -12f)
                arcTo(12f, 12f, 0f, false, false, 196f, 72f)
                close()
                moveTo(60f, 116f)
                arcToRelative(12f, 12f, 0f, true, false, 12f, 12f)
                arcTo(12f, 12f, 0f, false, false, 60f, 116f)
                close()
                moveToRelative(68f, 0f)
                arcToRelative(12f, 12f, 0f, true, false, 12f, 12f)
                arcTo(12f, 12f, 0f, false, false, 128f, 116f)
                close()
                moveToRelative(68f, 0f)
                arcToRelative(12f, 12f, 0f, true, false, 12f, 12f)
                arcTo(12f, 12f, 0f, false, false, 196f, 116f)
                close()
                moveTo(60f, 184f)
                arcToRelative(12f, 12f, 0f, true, false, 12f, 12f)
                arcTo(12f, 12f, 0f, false, false, 60f, 184f)
                close()
                moveToRelative(68f, 0f)
                arcToRelative(12f, 12f, 0f, true, false, 12f, 12f)
                arcTo(12f, 12f, 0f, false, false, 128f, 184f)
                close()
                moveToRelative(68f, 0f)
                arcToRelative(12f, 12f, 0f, true, false, 12f, 12f)
                arcTo(12f, 12f, 0f, false, false, 196f, 184f)
                close()
            }
        }.build()
        return _DotsNine!!
    }

@Suppress("ObjectPropertyName")
private var _DotsNine: ImageVector? = null

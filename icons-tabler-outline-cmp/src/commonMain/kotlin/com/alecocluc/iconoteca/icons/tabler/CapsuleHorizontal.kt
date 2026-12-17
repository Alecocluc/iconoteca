package com.alecocluc.iconoteca.icons.tabler

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Tabler.Outline.CapsuleHorizontal: ImageVector
    get() {
        if (_CapsuleHorizontal != null) {
            return _CapsuleHorizontal!!
        }
        _CapsuleHorizontal = ImageVector.Builder(
            name = "CapsuleHorizontal",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(3f, 12f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, -6f)
                horizontalLineToRelative(6f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, 6f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineToRelative(-6f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, -6f)
            }
        }.build()
        return _CapsuleHorizontal!!
    }

@Suppress("ObjectPropertyName")
private var _CapsuleHorizontal: ImageVector? = null

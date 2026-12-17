package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ArrowArcLeft: ImageVector
    get() {
        if (_ArrowArcLeft != null) {
            return _ArrowArcLeft!!
        }
        _ArrowArcLeft = ImageVector.Builder(
            name = "ArrowArcLeft",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(88f, 152f)
                horizontalLineTo(24f)
                verticalLineTo(88f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(201.54f, 110.46f)
                arcToRelative(104f, 104f, 0f, false, false, -145.4f, -1.63f)
                lineTo(29.66f, 82.34f)
                arcTo(8f, 8f, 0f, false, false, 16f, 88f)
                verticalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, false, 5.66f, -13.66f)
                lineTo(67.47f, 120.16f)
                arcTo(88f, 88f, 0f, false, true, 216f, 184f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                arcTo(103.33f, 103.33f, 0f, false, false, 201.54f, 110.46f)
                close()
                moveTo(32f, 144f)
                verticalLineTo(107.31f)
                lineTo(68.69f, 144f)
                close()
            }
        }.build()
        return _ArrowArcLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowArcLeft: ImageVector? = null

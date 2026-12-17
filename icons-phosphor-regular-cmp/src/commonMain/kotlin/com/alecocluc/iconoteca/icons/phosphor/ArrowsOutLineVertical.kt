package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.ArrowsOutLineVertical: ImageVector
    get() {
        if (_ArrowsOutLineVertical != null) {
            return _ArrowsOutLineVertical!!
        }
        _ArrowsOutLineVertical = ImageVector.Builder(
            name = "ArrowsOutLineVertical",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 128f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(216f)
                arcTo(8f, 8f, 0f, false, true, 224f, 128f)
                close()
                moveTo(101.66f, 53.66f)
                lineTo(120f, 35.31f)
                verticalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(35.31f)
                lineToRelative(18.34f, 18.35f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, -11.32f)
                lineToRelative(-32f, -32f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, 0f)
                lineToRelative(-32f, 32f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 11.32f)
                close()
                moveToRelative(52.68f, 148.68f)
                lineTo(136f, 220.69f)
                verticalLineTo(160f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(60.69f)
                lineToRelative(-18.34f, -18.35f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, 11.32f)
                lineToRelative(32f, 32f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 0f)
                lineToRelative(32f, -32f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, -11.32f)
                close()
            }
        }.build()
        return _ArrowsOutLineVertical!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsOutLineVertical: ImageVector? = null

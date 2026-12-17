package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Tag: ImageVector
    get() {
        if (_Tag != null) {
            return _Tag!!
        }
        _Tag = ImageVector.Builder(
            name = "Tag",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(246.15f, 133.18f)
                lineTo(146.83f, 33.86f)
                arcTo(19.85f, 19.85f, 0f, false, false, 132.69f, 28f)
                horizontalLineTo(40f)
                arcTo(12f, 12f, 0f, false, false, 28f, 40f)
                verticalLineToRelative(92.69f)
                arcToRelative(19.85f, 19.85f, 0f, false, false, 5.86f, 14.14f)
                lineToRelative(99.32f, 99.32f)
                arcToRelative(20f, 20f, 0f, false, false, 28.28f, 0f)
                lineToRelative(84.69f, -84.69f)
                arcTo(20f, 20f, 0f, false, false, 246.15f, 133.18f)
                close()
                moveToRelative(-98.83f, 93.17f)
                lineTo(52f, 131f)
                verticalLineTo(52f)
                horizontalLineToRelative(79f)
                lineToRelative(95.32f, 95.32f)
                close()
                moveTo(100f, 84f)
                arcTo(16f, 16f, 0f, true, true, 84f, 68f)
                arcTo(16f, 16f, 0f, false, true, 100f, 84f)
                close()
            }
        }.build()
        return _Tag!!
    }

@Suppress("ObjectPropertyName")
private var _Tag: ImageVector? = null

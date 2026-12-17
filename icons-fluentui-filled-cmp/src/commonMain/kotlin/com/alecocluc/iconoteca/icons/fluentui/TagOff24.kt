package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TagOff24: ImageVector
    get() {
        if (_TagOff24 != null) {
            return _TagOff24!!
        }
        _TagOff24 = ImageVector.Builder(
            name = "TagOff24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(16f, 17.06f)
                lineToRelative(4.72f, 4.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, -1.06f)
                lineTo(3.28f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 1.06f)
                lineTo(6.94f, 8f)
                lineTo(3.5f, 11.46f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 0f, 4.6f)
                lineToRelative(4.46f, 4.45f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 4.6f, 0f)
                lineTo(16f, 17.06f)
                close()
                moveToRelative(5.05f, -5.05f)
                lineTo(18.06f, 15f)
                lineTo(9f, 5.94f)
                lineTo(12f, 2.95f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 2.3f, -0.95f)
                horizontalLineToRelative(5.46f)
                curveTo(21f, 2f, 22f, 3f, 22f, 4.25f)
                verticalLineToRelative(5.46f)
                curveToRelative(0f, 0.86f, -0.34f, 1.69f, -0.95f, 2.3f)
                close()
                moveTo(17f, 5.51f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                close()
            }
        }.build()
        return _TagOff24!!
    }

@Suppress("ObjectPropertyName")
private var _TagOff24: ImageVector? = null

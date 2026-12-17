package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Autocorrect24: ImageVector
    get() {
        if (_Autocorrect24 != null) {
            return _Autocorrect24!!
        }
        _Autocorrect24 = ImageVector.Builder(
            name = "Autocorrect24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.6f, 4.72f)
                arcToRelative(3f, 3f, 0f, false, true, 0.94f, 0.95f)
                lineToRelative(2.87f, 4.58f)
                horizontalLineToRelative(4.09f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 2f)
                horizontalLineToRelative(-2.75f)
                arcToRelative(5f, 5f, 0f, true, true, -4f, -2f)
                horizontalLineToRelative(0.3f)
                lineToRelative(-0.28f, -0.45f)
                lineToRelative(-1.92f, -3.07f)
                arcToRelative(1f, 1f, 0f, false, false, -1.63f, -0.1f)
                lineToRelative(-0.07f, 0.1f)
                lineTo(3.6f, 18.78f)
                arcToRelative(1f, 1f, 0f, false, true, -1.75f, -0.96f)
                lineToRelative(0.05f, -0.1f)
                lineTo(9.46f, 5.67f)
                arcToRelative(3f, 3f, 0f, false, true, 4.13f, -0.95f)
                close()
                moveToRelative(1.15f, 7.53f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 6f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, -6f)
                close()
            }
        }.build()
        return _Autocorrect24!!
    }

@Suppress("ObjectPropertyName")
private var _Autocorrect24: ImageVector? = null

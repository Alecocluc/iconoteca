package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Wrench24: ImageVector
    get() {
        if (_Wrench24 != null) {
            return _Wrench24!!
        }
        _Wrench24 = ImageVector.Builder(
            name = "Wrench24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF2BDABE), 1f to Color(0xFF0067BF), start = Offset(10.13f, 3.25f), end = Offset(13.69f, 22.71f), tileMode = TileMode.Clamp),
            ) {
                moveTo(16.5f, 2f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -5.35f, 6.79f)
                lineToRelative(-8.3f, 8.31f)
                arcToRelative(2.87f, 2.87f, 0f, true, false, 4.05f, 4.06f)
                lineToRelative(8.31f, -8.31f)
                arcToRelative(5.51f, 5.51f, 0f, false, false, 6.5f, -7.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.23f, -0.29f)
                lineToRelative(-2.45f, 2.45f)
                curveToRelative(-0.3f, 0.29f, -0.77f, 0.29f, -1.06f, 0f)
                lineToRelative(-0.88f, -0.88f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                lineToRelative(2.45f, -2.45f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.3f, -1.24f)
                arcTo(5.5f, 5.5f, 0f, false, false, 16.5f, 2f)
                close()
            }
        }.build()
        return _Wrench24!!
    }

@Suppress("ObjectPropertyName")
private var _Wrench24: ImageVector? = null

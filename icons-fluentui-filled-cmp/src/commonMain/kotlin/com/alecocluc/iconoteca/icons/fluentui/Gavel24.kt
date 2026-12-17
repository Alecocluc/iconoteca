package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Gavel24: ImageVector
    get() {
        if (_Gavel24 != null) {
            return _Gavel24!!
        }
        _Gavel24 = ImageVector.Builder(
            name = "Gavel24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.73f, 2.71f)
                curveToRelative(0.98f, -0.98f, 2.6f, -0.85f, 3.4f, 0.27f)
                lineToRelative(0.33f, 0.44f)
                lineToRelative(-6.47f, 6.47f)
                lineToRelative(-0.38f, -0.25f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, -0.35f, -3.46f)
                lineToRelative(3.47f, -3.47f)
                close()
                moveToRelative(-1.47f, 8.03f)
                lineToRelative(2.56f, 1.7f)
                curveToRelative(0.09f, 0.07f, 0.16f, 0.14f, 0.22f, 0.23f)
                lineToRelative(1.23f, 1.94f)
                lineToRelative(6.01f, -6.01f)
                lineToRelative(-2.15f, -1.57f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.16f, -0.16f)
                lineToRelative(-1.62f, -2.22f)
                lineToRelative(-6.1f, 6.1f)
                close()
                moveToRelative(5.1f, 5.59f)
                lineToRelative(-0.26f, -0.42f)
                lineToRelative(6.41f, -6.42f)
                lineToRelative(0.51f, 0.37f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 0.27f, 3.41f)
                lineToRelative(-3.44f, 3.44f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, -3.49f, -0.38f)
                close()
                moveTo(9.34f, 12.3f)
                lineToRelative(-6.07f, 5.96f)
                arcToRelative(1.76f, 1.76f, 0f, true, false, 2.47f, 2.5f)
                lineToRelative(6.09f, -6.09f)
                lineToRelative(-0.8f, -1.24f)
                lineToRelative(-1.69f, -1.13f)
                close()
                moveToRelative(5.41f, 6.7f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, 1.5f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, 1.5f)
                horizontalLineToRelative(8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-4.5f)
                close()
            }
        }.build()
        return _Gavel24!!
    }

@Suppress("ObjectPropertyName")
private var _Gavel24: ImageVector? = null

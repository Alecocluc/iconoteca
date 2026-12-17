package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Incognito12: ImageVector
    get() {
        if (_Incognito12 != null) {
            return _Incognito12!!
        }
        _Incognito12 = ImageVector.Builder(
            name = "Incognito12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.75f, 6.5f)
                arcTo(2.25f, 2.25f, 0f, true, true, 6.51f, 9f)
                horizontalLineTo(5.5f)
                arcToRelative(2.25f, 2.25f, 0f, true, true, -0.12f, -1f)
                horizontalLineToRelative(1.26f)
                curveToRelative(0.31f, -0.87f, 1.14f, -1.5f, 2.12f, -1.5f)
                close()
                moveToRelative(-5.5f, 1f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, -2.5f)
                close()
                moveToRelative(5.5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, -2.5f)
                close()
                moveTo(7.38f, 1f)
                curveToRelative(0.57f, 0f, 1.09f, 0.32f, 1.34f, 0.83f)
                lineTo(10f, 4.39f)
                lineToRelative(0.24f, 0.04f)
                arcToRelative(11.06f, 11.06f, 0f, false, true, 0.38f, 0.08f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.24f, 0.98f)
                lineToRelative(-0.34f, -0.08f)
                arcTo(19.75f, 19.75f, 0f, false, false, 6f, 5f)
                arcToRelative(20.86f, 20.86f, 0f, false, false, -4.04f, 0.41f)
                lineToRelative(-0.34f, 0.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.24f, -0.97f)
                lineToRelative(0.1f, -0.02f)
                lineToRelative(0.28f, -0.06f)
                lineTo(2f, 4.4f)
                lineToRelative(1.28f, -2.56f)
                curveToRelative(0.25f, -0.5f, 0.77f, -0.83f, 1.34f, -0.83f)
                horizontalLineToRelative(2.76f)
                close()
            }
        }.build()
        return _Incognito12!!
    }

@Suppress("ObjectPropertyName")
private var _Incognito12: ImageVector? = null

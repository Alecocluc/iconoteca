package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Ribbon20: ImageVector
    get() {
        if (_Ribbon20 != null) {
            return _Ribbon20!!
        }
        _Ribbon20 = ImageVector.Builder(
            name = "Ribbon20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 8f)
                curveToRelative(0f, 1.78f, -0.77f, 3.37f, -2f, 4.47f)
                verticalLineToRelative(5.03f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.75f, 0.43f)
                lineTo(10f, 16.08f)
                lineToRelative(-3.25f, 1.85f)
                arcTo(0.5f, 0.5f, 0f, false, true, 6f, 17.5f)
                verticalLineToRelative(-5.03f)
                arcTo(5.98f, 5.98f, 0f, false, true, 10f, 2f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, 6f)
                close()
                moveToRelative(-6f, 6f)
                curveToRelative(-1.1f, 0f, -2.12f, -0.3f, -3f, -0.8f)
                verticalLineToRelative(3.44f)
                lineToRelative(2.75f, -1.57f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.5f, 0f)
                lineTo(13f, 16.64f)
                verticalLineTo(13.2f)
                curveToRelative(-0.88f, 0.5f, -1.9f, 0.8f, -3f, 0.8f)
                close()
                moveToRelative(0f, -1f)
                arcToRelative(5f, 5f, 0f, true, false, 0f, -10f)
                arcToRelative(5f, 5f, 0f, false, false, 0f, 10f)
                close()
            }
        }.build()
        return _Ribbon20!!
    }

@Suppress("ObjectPropertyName")
private var _Ribbon20: ImageVector? = null

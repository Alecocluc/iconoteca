package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Premium28: ImageVector
    get() {
        if (_Premium28 != null) {
            return _Premium28!!
        }
        _Premium28 = ImageVector.Builder(
            name = "Premium28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.75f, 3f)
                curveToRelative(0.3f, 0f, 0.6f, 0.14f, 0.78f, 0.37f)
                lineToRelative(0.07f, 0.11f)
                lineToRelative(4.25f, 7f)
                arcToRelative(1f, 1f, 0f, false, true, -0.01f, 1.06f)
                lineToRelative(-0.08f, 0.1f)
                lineToRelative(-11f, 13f)
                arcToRelative(1f, 1f, 0f, false, true, -1.44f, 0.1f)
                lineToRelative(-0.08f, -0.1f)
                lineToRelative(-11f, -13f)
                arcToRelative(1f, 1f, 0f, false, true, -0.15f, -1.05f)
                lineToRelative(0.06f, -0.1f)
                lineToRelative(4.25f, -7f)
                arcTo(1f, 1f, 0f, false, true, 7.12f, 3f)
                lineTo(7.25f, 3f)
                horizontalLineToRelative(13.5f)
                close()
                moveToRelative(-3.23f, 9f)
                horizontalLineToRelative(-7.04f)
                lineTo(14f, 20.67f)
                lineTo(17.52f, 12f)
                close()
                moveToRelative(5.32f, 0f)
                horizontalLineToRelative(-3.17f)
                lineToRelative(-2.91f, 7.2f)
                lineToRelative(6.08f, -7.2f)
                close()
                moveTo(8.33f, 12f)
                horizontalLineTo(5.16f)
                lineToRelative(6.08f, 7.2f)
                lineTo(8.33f, 12f)
                close()
                moveToRelative(1.34f, -7f)
                horizontalLineTo(7.81f)
                lineToRelative(-3.03f, 5f)
                horizontalLineToRelative(3.46f)
                lineToRelative(1.43f, -5f)
                close()
                moveToRelative(6.58f, 0f)
                horizontalLineToRelative(-4.5f)
                lineToRelative(-1.43f, 5f)
                horizontalLineToRelative(7.36f)
                lineToRelative(-1.43f, -5f)
                close()
                moveToRelative(3.94f, 0f)
                horizontalLineToRelative(-1.87f)
                lineToRelative(1.43f, 5f)
                horizontalLineToRelative(3.47f)
                lineTo(20.2f, 5f)
                close()
            }
        }.build()
        return _Premium28!!
    }

@Suppress("ObjectPropertyName")
private var _Premium28: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DataArea20: ImageVector
    get() {
        if (_DataArea20 != null) {
            return _DataArea20!!
        }
        _DataArea20 = ImageVector.Builder(
            name = "DataArea20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.5f, 2f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(6.23f)
                lineToRelative(3.8f, -1.69f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.45f, 0.03f)
                lineToRelative(3.2f, 1.83f)
                lineTo(15.2f, 5.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.81f, 0.39f)
                verticalLineTo(17f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-13f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 15.5f)
                verticalLineToRelative(-13f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveTo(15f, 17f)
                verticalLineTo(6.54f)
                lineToRelative(-4.19f, 3.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.56f, 0.04f)
                lineTo(6.97f, 8.06f)
                lineTo(3f, 9.82f)
                verticalLineToRelative(5.68f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(15f)
                close()
            }
        }.build()
        return _DataArea20!!
    }

@Suppress("ObjectPropertyName")
private var _DataArea20: ImageVector? = null

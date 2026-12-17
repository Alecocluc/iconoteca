package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DataArea20: ImageVector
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
                moveTo(2.75f, 2f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(12.5f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(12.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(4.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 2f, 15.25f)
                verticalLineTo(2.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveTo(16f, 5.5f)
                verticalLineToRelative(10f)
                horizontalLineTo(4.75f)
                arcToRelative(0.25f, 0.25f, 0f, false, true, -0.25f, -0.25f)
                verticalLineTo(8.06f)
                lineToRelative(2.3f, -1.02f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.45f, 0.03f)
                lineToRelative(3.2f, 1.83f)
                lineTo(15.2f, 5.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.81f, 0.39f)
                close()
            }
        }.build()
        return _DataArea20!!
    }

@Suppress("ObjectPropertyName")
private var _DataArea20: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DataArea24: ImageVector
    get() {
        if (_DataArea24 != null) {
            return _DataArea24!!
        }
        _DataArea24 = ImageVector.Builder(
            name = "DataArea24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 3f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(13.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(20f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(6.5f)
                arcTo(3.5f, 3.5f, 0f, false, true, 3f, 17.5f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
                moveToRelative(15.5f, 3.75f)
                verticalLineTo(18f)
                horizontalLineToRelative(-13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(9.16f)
                lineToRelative(2.16f, -1.08f)
                curveToRelative(0.23f, -0.11f, 0.5f, -0.1f, 0.72f, 0.02f)
                lineToRelative(3.82f, 2.25f)
                lineToRelative(5.6f, -4.2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.2f, 0.6f)
                close()
            }
        }.build()
        return _DataArea24!!
    }

@Suppress("ObjectPropertyName")
private var _DataArea24: ImageVector? = null

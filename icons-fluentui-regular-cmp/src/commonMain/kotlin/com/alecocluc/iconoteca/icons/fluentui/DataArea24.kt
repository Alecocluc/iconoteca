package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DataArea24: ImageVector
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
                moveTo(3.75f, 3f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(6.26f)
                lineToRelative(3.65f, -1.92f)
                curveToRelative(0.23f, -0.12f, 0.5f, -0.12f, 0.73f, 0.01f)
                lineToRelative(3.82f, 2.25f)
                lineToRelative(5.6f, -4.2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.2f, 0.6f)
                verticalLineTo(19.5f)
                horizontalLineToRelative(0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-14f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 17.75f)
                verticalLineToRelative(-14f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveTo(18f, 19.5f)
                verticalLineTo(8.25f)
                lineToRelative(-4.8f, 3.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.83f, 0.05f)
                lineTo(8.48f, 9.6f)
                lineTo(4.5f, 11.7f)
                verticalLineToRelative(6.05f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineTo(18f)
                close()
            }
        }.build()
        return _DataArea24!!
    }

@Suppress("ObjectPropertyName")
private var _DataArea24: ImageVector? = null

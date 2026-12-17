package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.RecordStop48: ImageVector
    get() {
        if (_RecordStop48 != null) {
            return _RecordStop48!!
        }
        _RecordStop48 = ImageVector.Builder(
            name = "RecordStop48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 15f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(14f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(14f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(17f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(17f)
                close()
                moveToRelative(27f, 9f)
                arcToRelative(20f, 20f, 0f, true, true, -40f, 0f)
                arcToRelative(20f, 20f, 0f, false, true, 40f, 0f)
                close()
                moveToRelative(-2.5f, 0f)
                arcToRelative(17.5f, 17.5f, 0f, true, false, -35f, 0f)
                arcToRelative(17.5f, 17.5f, 0f, false, false, 35f, 0f)
                close()
            }
        }.build()
        return _RecordStop48!!
    }

@Suppress("ObjectPropertyName")
private var _RecordStop48: ImageVector? = null

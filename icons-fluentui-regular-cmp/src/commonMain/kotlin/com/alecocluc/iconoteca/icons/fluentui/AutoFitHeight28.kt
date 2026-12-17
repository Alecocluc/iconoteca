package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.AutoFitHeight28: ImageVector
    get() {
        if (_AutoFitHeight28 != null) {
            return _AutoFitHeight28!!
        }
        _AutoFitHeight28 = ImageVector.Builder(
            name = "AutoFitHeight28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.25f, 23.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(6.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(14.5f)
                close()
                moveTo(13.53f, 7.17f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1f, 0.05f)
                lineToRelative(3.25f, 3.25f)
                lineToRelative(0.05f, 0.06f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.05f, 1.05f)
                lineToRelative(-0.06f, -0.05f)
                lineToRelative(-1.97f, -1.97f)
                verticalLineToRelative(8.88f)
                lineToRelative(1.97f, -1.97f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, 1.06f)
                lineToRelative(-3.25f, 3.25f)
                curveToRelative(-0.3f, 0.3f, -0.77f, 0.3f, -1.06f, 0f)
                lineToRelative(-3.25f, -3.25f)
                lineToRelative(-0.05f, -0.06f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.05f, -1.05f)
                lineToRelative(0.06f, 0.05f)
                lineToRelative(1.97f, 1.97f)
                verticalLineTo(9.56f)
                lineToRelative(-1.97f, 1.97f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                lineToRelative(3.25f, -3.25f)
                lineToRelative(0.06f, -0.05f)
                close()
                moveTo(21.25f, 3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(6.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(14.5f)
                close()
            }
        }.build()
        return _AutoFitHeight28!!
    }

@Suppress("ObjectPropertyName")
private var _AutoFitHeight28: ImageVector? = null

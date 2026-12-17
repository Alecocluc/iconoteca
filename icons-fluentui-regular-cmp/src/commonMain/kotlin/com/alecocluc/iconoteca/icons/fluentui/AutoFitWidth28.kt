package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.AutoFitWidth28: ImageVector
    get() {
        if (_AutoFitWidth28 != null) {
            return _AutoFitWidth28!!
        }
        _AutoFitWidth28 = ImageVector.Builder(
            name = "AutoFitWidth28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.75f, 6f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(14.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(6.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveToRelative(20.5f, 0f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(14.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(6.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveToRelative(-7.78f, 4.22f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                lineToRelative(3.25f, 3.25f)
                curveToRelative(0.3f, 0.3f, 0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(-3.25f, 3.25f)
                lineToRelative(-0.06f, 0.05f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.05f, -1.05f)
                lineToRelative(0.05f, -0.06f)
                lineToRelative(1.97f, -1.97f)
                horizontalLineTo(9.56f)
                lineToRelative(1.97f, 1.97f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, 1.06f)
                lineToRelative(-3.25f, -3.25f)
                lineToRelative(-0.05f, -0.06f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.05f, -1f)
                lineToRelative(3.25f, -3.25f)
                lineToRelative(0.06f, -0.05f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.05f, 1.05f)
                lineToRelative(-0.05f, 0.06f)
                lineToRelative(-1.97f, 1.97f)
                horizontalLineToRelative(8.88f)
                lineToRelative(-1.97f, -1.97f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                close()
            }
        }.build()
        return _AutoFitWidth28!!
    }

@Suppress("ObjectPropertyName")
private var _AutoFitWidth28: ImageVector? = null

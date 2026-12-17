package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Speaker024: ImageVector
    get() {
        if (_Speaker024 != null) {
            return _Speaker024!!
        }
        _Speaker024 = ImageVector.Builder(
            name = "Speaker024",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.7f, 3.44f)
                curveToRelative(0.2f, 0.23f, 0.3f, 0.51f, 0.3f, 0.8f)
                verticalLineToRelative(15.51f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -2.06f, 0.95f)
                lineToRelative(-4.96f, -4.2f)
                horizontalLineTo(4.25f)
                curveToRelative(-1.24f, 0f, -2.25f, -1f, -2.25f, -2.25f)
                verticalLineToRelative(-4.5f)
                curveTo(2f, 8.5f, 3f, 7.5f, 4.25f, 7.5f)
                horizontalLineToRelative(3.73f)
                lineToRelative(4.96f, -4.2f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, 0.14f)
                close()
                moveTo(13.5f, 4.8f)
                lineToRelative(-4.98f, 4.2f)
                horizontalLineTo(4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.76f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(4.27f)
                lineToRelative(4.98f, 4.21f)
                verticalLineTo(4.79f)
                close()
            }
        }.build()
        return _Speaker024!!
    }

@Suppress("ObjectPropertyName")
private var _Speaker024: ImageVector? = null

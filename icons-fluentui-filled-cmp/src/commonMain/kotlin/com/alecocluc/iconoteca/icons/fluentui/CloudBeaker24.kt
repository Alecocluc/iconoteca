package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CloudBeaker24: ImageVector
    get() {
        if (_CloudBeaker24 != null) {
            return _CloudBeaker24!!
        }
        _CloudBeaker24 = ImageVector.Builder(
            name = "CloudBeaker24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.08f, 9.02f)
                arcTo(6f, 6f, 0f, false, true, 18f, 10f)
                horizontalLineToRelative(-2.25f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -0.25f, 3.48f)
                verticalLineToRelative(1.71f)
                arcToRelative(1f, 1f, 0f, false, true, -0.13f, 0.5f)
                lineTo(14.05f, 18f)
                horizontalLineTo(6.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -0.42f, -8.98f)
                close()
                moveTo(16.5f, 12.5f)
                horizontalLineToRelative(-0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-0.75f)
                verticalLineToRelative(2.7f)
                curveToRelative(0f, 0.34f, 0.1f, 0.69f, 0.26f, 0.99f)
                lineToRelative(0.47f, 0.81f)
                horizontalLineToRelative(-5.46f)
                lineToRelative(0.47f, -0.81f)
                arcToRelative(2f, 2f, 0f, false, false, 0.26f, -1f)
                verticalLineTo(12.5f)
                close()
                moveToRelative(-2.3f, 7.26f)
                lineToRelative(1f, -1.76f)
                horizontalLineToRelative(6.6f)
                lineToRelative(1f, 1.76f)
                arcTo(1.5f, 1.5f, 0f, false, true, 21.5f, 22f)
                horizontalLineToRelative(-6f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.3f, -2.24f)
                close()
            }
        }.build()
        return _CloudBeaker24!!
    }

@Suppress("ObjectPropertyName")
private var _CloudBeaker24: ImageVector? = null

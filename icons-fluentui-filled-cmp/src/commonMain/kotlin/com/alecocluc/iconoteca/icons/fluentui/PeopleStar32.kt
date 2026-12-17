package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PeopleStar32: ImageVector
    get() {
        if (_PeopleStar32 != null) {
            return _PeopleStar32!!
        }
        _PeopleStar32 = ImageVector.Builder(
            name = "PeopleStar32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.5f, 14f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, 0f, -11f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 0f, 11f)
                close()
                moveTo(23f, 14f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, -8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                close()
                moveToRelative(-9f, 9f)
                curveToRelative(0f, -2.71f, 1.2f, -5.14f, 3.1f, -6.8f)
                arcTo(3f, 3f, 0f, false, false, 16f, 16f)
                horizontalLineTo(5f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(0.15f)
                reflectiveCurveTo(2f, 25f, 10.5f, 25f)
                curveToRelative(1.44f, 0f, 2.64f, -0.17f, 3.63f, -0.45f)
                arcTo(9.06f, 9.06f, 0f, false, true, 14f, 23f)
                close()
                moveToRelative(16.5f, 0f)
                arcToRelative(7.5f, 7.5f, 0f, true, true, -15f, 0f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 15f, 0f)
                close()
                moveToRelative(-8.21f, -4.86f)
                lineToRelative(-0.94f, 2.83f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.43f, 1.36f)
                lineToRelative(2.4f, 1.7f)
                lineToRelative(-0.92f, 2.8f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.14f, 0.84f)
                lineTo(23f, 25.93f)
                lineToRelative(2.46f, 1.74f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.14f, -0.84f)
                lineToRelative(-0.93f, -2.8f)
                lineToRelative(2.41f, -1.7f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.43f, -1.36f)
                horizontalLineToRelative(-3f)
                lineToRelative(-0.94f, -2.83f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.42f, 0f)
                close()
            }
        }.build()
        return _PeopleStar32!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleStar32: ImageVector? = null

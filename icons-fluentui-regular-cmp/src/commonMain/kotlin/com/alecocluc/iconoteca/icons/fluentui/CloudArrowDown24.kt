package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CloudArrowDown24: ImageVector
    get() {
        if (_CloudArrowDown24 != null) {
            return _CloudArrowDown24!!
        }
        _CloudArrowDown24 = ImageVector.Builder(
            name = "CloudArrowDown24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 4.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -4.5f, 4.29f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.74f, 0.71f)
                horizontalLineTo(6.5f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 6f)
                horizontalLineToRelative(3.58f)
                arcToRelative(6.55f, 6.55f, 0f, false, false, -0.06f, 1.5f)
                horizontalLineTo(6.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -0.42f, -8.98f)
                arcToRelative(6f, 6f, 0f, false, true, 11.84f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 4.05f, 4.97f)
                arcToRelative(6.53f, 6.53f, 0f, false, false, -1.8f, -1.85f)
                arcTo(3f, 3f, 0f, false, false, 17.5f, 9.5f)
                horizontalLineToRelative(-0.26f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.74f, -0.71f)
                arcTo(4.5f, 4.5f, 0f, false, false, 12f, 4.5f)
                close()
                moveToRelative(10f, 12f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 11f, 0f)
                close()
                moveToRelative(-5f, -3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(4.8f)
                lineToRelative(-1.65f, -1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(2.5f, 2.5f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(2.5f, -2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineTo(17f, 18.29f)
                verticalLineTo(13.5f)
                close()
            }
        }.build()
        return _CloudArrowDown24!!
    }

@Suppress("ObjectPropertyName")
private var _CloudArrowDown24: ImageVector? = null

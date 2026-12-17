package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.HeadphonesMonoaural20: ImageVector
    get() {
        if (_HeadphonesMonoaural20 != null) {
            return _HeadphonesMonoaural20!!
        }
        _HeadphonesMonoaural20 = ImageVector.Builder(
            name = "HeadphonesMonoaural20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 2f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                verticalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-6f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineTo(17f)
                verticalLineToRelative(-1f)
                arcTo(7f, 7f, 0f, false, false, 3.15f, 8.57f)
                arcToRelative(0.53f, 0.53f, 0f, false, true, -0.51f, 0.43f)
                arcToRelative(0.48f, 0.48f, 0f, false, true, -0.48f, -0.56f)
                arcTo(8f, 8f, 0f, false, true, 10f, 2f)
                close()
                moveToRelative(4f, 15f)
                horizontalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(5f)
                close()
            }
        }.build()
        return _HeadphonesMonoaural20!!
    }

@Suppress("ObjectPropertyName")
private var _HeadphonesMonoaural20: ImageVector? = null

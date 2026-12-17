package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.HeadphonesMonoaural16: ImageVector
    get() {
        if (_HeadphonesMonoaural16 != null) {
            return _HeadphonesMonoaural16!!
        }
        _HeadphonesMonoaural16 = ImageVector.Builder(
            name = "HeadphonesMonoaural16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 1f)
                arcToRelative(7f, 7f, 0f, false, true, 7f, 7f)
                verticalLineToRelative(4.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineTo(14f)
                verticalLineTo(8f)
                arcTo(6f, 6f, 0f, false, false, 2.17f, 6.58f)
                arcToRelative(0.54f, 0.54f, 0f, false, true, -0.51f, 0.42f)
                arcToRelative(0.48f, 0.48f, 0f, false, true, -0.48f, -0.57f)
                arcTo(7f, 7f, 0f, false, true, 8f, 1f)
                close()
                moveToRelative(3f, 13f)
                horizontalLineToRelative(1.5f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(10f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(4f)
                close()
            }
        }.build()
        return _HeadphonesMonoaural16!!
    }

@Suppress("ObjectPropertyName")
private var _HeadphonesMonoaural16: ImageVector? = null

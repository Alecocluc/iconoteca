package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Scales20: ImageVector
    get() {
        if (_Scales20 != null) {
            return _Scales20!!
        }
        _Scales20 = ImageVector.Builder(
            name = "Scales20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.5f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                horizontalLineToRelative(0.75f)
                lineTo(2.08f, 9.22f)
                arcToRelative(0.95f, 0.95f, 0f, false, false, -0.08f, 0.4f)
                arcToRelative(3f, 3f, 0f, false, false, 6f, 0f)
                arcToRelative(0.95f, 0.95f, 0f, false, false, -0.08f, -0.4f)
                lineTo(5.75f, 4f)
                horizontalLineTo(9.5f)
                verticalLineToRelative(10f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, 4f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -4f)
                horizontalLineToRelative(-3.5f)
                verticalLineTo(4f)
                horizontalLineToRelative(3.75f)
                lineToRelative(-2.17f, 5.22f)
                arcToRelative(0.96f, 0.96f, 0f, false, false, -0.08f, 0.4f)
                arcToRelative(3f, 3f, 0f, false, false, 6f, 0f)
                arcToRelative(0.96f, 0.96f, 0f, false, false, -0.08f, -0.4f)
                lineTo(15.75f, 4f)
                horizontalLineToRelative(0.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-13f)
                close()
                moveTo(5f, 11.5f)
                arcTo(2f, 2f, 0f, false, true, 3.06f, 10f)
                horizontalLineToRelative(3.88f)
                arcTo(2f, 2f, 0f, false, true, 5f, 11.5f)
                close()
                moveToRelative(0f, -6.7f)
                lineTo(6.75f, 9f)
                horizontalLineToRelative(-3.5f)
                lineTo(5f, 4.8f)
                close()
                moveTo(6f, 15f)
                horizontalLineToRelative(8f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 2f)
                horizontalLineTo(6f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                close()
                moveToRelative(10.75f, -6f)
                horizontalLineToRelative(-3.5f)
                lineTo(15f, 4.8f)
                lineTo(16.75f, 9f)
                close()
                moveToRelative(-3.69f, 1f)
                horizontalLineToRelative(3.88f)
                arcToRelative(2f, 2f, 0f, false, true, -3.88f, 0f)
                close()
            }
        }.build()
        return _Scales20!!
    }

@Suppress("ObjectPropertyName")
private var _Scales20: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Scales32: ImageVector
    get() {
        if (_Scales32 != null) {
            return _Scales32!!
        }
        _Scales32 = ImageVector.Builder(
            name = "Scales32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(22f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-1.43f)
                lineToRelative(3.37f, 9.15f)
                arcToRelative(1f, 1f, 0f, false, true, 0.06f, 0.35f)
                curveToRelative(0f, 2.58f, -1.92f, 4.5f, -4.5f, 4.5f)
                arcToRelative(4.39f, 4.39f, 0f, false, true, -4.5f, -4.5f)
                arcToRelative(1f, 1f, 0f, false, true, 0.06f, -0.35f)
                lineTo(23.43f, 6f)
                horizontalLineTo(17f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(6f)
                arcToRelative(3f, 3f, 0f, true, true, 0f, 6f)
                horizontalLineTo(9f)
                arcToRelative(3f, 3f, 0f, false, true, 0f, -6f)
                horizontalLineToRelative(6f)
                verticalLineTo(6f)
                horizontalLineTo(8.44f)
                lineToRelative(3.5f, 9.14f)
                arcToRelative(1f, 1f, 0f, false, true, 0.06f, 0.36f)
                curveToRelative(0f, 2.58f, -1.92f, 4.5f, -4.5f, 4.5f)
                arcTo(4.39f, 4.39f, 0f, false, true, 3f, 15.5f)
                arcToRelative(1f, 1f, 0f, false, true, 0.07f, -0.36f)
                lineTo(6.56f, 6f)
                horizontalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
                moveToRelative(4f, 20f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(14f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                close()
                moveTo(7.5f, 9.14f)
                lineTo(5.45f, 14.5f)
                horizontalLineToRelative(4.1f)
                lineTo(7.5f, 9.14f)
                close()
                moveToRelative(2.32f, 7.36f)
                horizontalLineTo(5.18f)
                curveToRelative(0.35f, 0.92f, 1.21f, 1.5f, 2.32f, 1.5f)
                curveToRelative(1.1f, 0f, 1.97f, -0.58f, 2.32f, -1.5f)
                close()
                moveTo(24.5f, 18f)
                curveToRelative(1.1f, 0f, 1.97f, -0.58f, 2.32f, -1.5f)
                horizontalLineToRelative(-4.64f)
                curveToRelative(0.35f, 0.92f, 1.21f, 1.5f, 2.32f, 1.5f)
                close()
                moveToRelative(-2.07f, -3.5f)
                horizontalLineToRelative(4.14f)
                lineTo(24.5f, 8.9f)
                lineToRelative(-2.07f, 5.6f)
                close()
            }
        }.build()
        return _Scales32!!
    }

@Suppress("ObjectPropertyName")
private var _Scales32: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TargetArrow20: ImageVector
    get() {
        if (_TargetArrow20 != null) {
            return _TargetArrow20!!
        }
        _TargetArrow20 = ImageVector.Builder(
            name = "TargetArrow20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.6f, 7.52f)
                arcToRelative(8f, 8f, 0f, true, true, -5.11f, -5.13f)
                lineToRelative(-1.05f, 1.05f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.16f, 0.19f)
                arcToRelative(6.5f, 6.5f, 0f, true, false, 5.09f, 5.1f)
                lineToRelative(0.2f, -0.17f)
                lineToRelative(1.03f, -1.04f)
                close()
                moveTo(14.9f, 9f)
                arcToRelative(5.02f, 5.02f, 0f, false, true, -4.9f, 6f)
                arcToRelative(5f, 5f, 0f, true, true, 1f, -9.9f)
                verticalLineToRelative(1.55f)
                arcTo(3.5f, 3.5f, 0f, true, false, 13.35f, 9f)
                horizontalLineToRelative(1.55f)
                close()
                moveTo(10f, 11.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.45f, -1.89f)
                lineToRelative(1.58f, -1.58f)
                arcToRelative(0.74f, 0.74f, 0f, false, false, 0.03f, -0.03f)
                horizontalLineToRelative(2.44f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.35f, -0.15f)
                lineToRelative(2f, -2f)
                arcTo(0.5f, 0.5f, 0f, false, false, 17.5f, 5f)
                horizontalLineTo(15f)
                verticalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.85f, -0.35f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.15f, 0.35f)
                verticalLineToRelative(2.44f)
                arcToRelative(0.76f, 0.76f, 0f, false, false, -0.03f, 0.03f)
                lineToRelative(-1.58f, 1.58f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -0.4f, 2.95f)
                close()
            }
        }.build()
        return _TargetArrow20!!
    }

@Suppress("ObjectPropertyName")
private var _TargetArrow20: ImageVector? = null

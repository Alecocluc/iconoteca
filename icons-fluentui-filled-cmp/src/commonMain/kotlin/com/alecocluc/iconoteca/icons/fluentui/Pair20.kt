package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Pair20: ImageVector
    get() {
        if (_Pair20 != null) {
            return _Pair20!!
        }
        _Pair20 = ImageVector.Builder(
            name = "Pair20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 3.5f)
                curveToRelative(0f, 0.56f, 0.3f, 1.04f, 0.75f, 1.3f)
                verticalLineToRelative(6.4f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 2.05f, 2.05f)
                horizontalLineToRelative(1.95f)
                verticalLineToRelative(1.95f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 2.05f, 2.05f)
                horizontalLineToRelative(6.4f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 2.05f, -2.05f)
                verticalLineTo(8.8f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -2.05f, -2.05f)
                horizontalLineToRelative(-1.95f)
                verticalLineTo(4.8f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -2.05f, -2.05f)
                horizontalLineTo(4.8f)
                arcTo(1.5f, 1.5f, 0f, false, false, 2f, 3.5f)
                close()
                moveToRelative(6.8f, 12.25f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.55f, -0.55f)
                verticalLineToRelative(-1.95f)
                horizontalLineToRelative(2.95f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 2.05f, -2.05f)
                verticalLineTo(8.25f)
                horizontalLineToRelative(1.95f)
                curveToRelative(0.13f, 0.23f, 0.32f, 0.42f, 0.55f, 0.55f)
                verticalLineToRelative(6.4f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.55f, 0.55f)
                horizontalLineTo(8.8f)
                close()
                moveTo(4.25f, 11.2f)
                verticalLineTo(4.8f)
                curveToRelative(0.23f, -0.13f, 0.42f, -0.32f, 0.55f, -0.55f)
                horizontalLineToRelative(6.4f)
                curveToRelative(0.13f, 0.23f, 0.32f, 0.42f, 0.55f, 0.55f)
                verticalLineToRelative(1.95f)
                horizontalLineTo(8.8f)
                arcTo(1.5f, 1.5f, 0f, true, false, 6.75f, 8.8f)
                verticalLineToRelative(2.95f)
                horizontalLineTo(4.8f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.55f, -0.55f)
                close()
                moveToRelative(7.5f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.55f, 0.55f)
                horizontalLineTo(8.25f)
                verticalLineTo(8.8f)
                curveToRelative(0.23f, -0.13f, 0.42f, -0.32f, 0.55f, -0.55f)
                horizontalLineToRelative(2.95f)
                verticalLineToRelative(2.95f)
                close()
            }
        }.build()
        return _Pair20!!
    }

@Suppress("ObjectPropertyName")
private var _Pair20: ImageVector? = null

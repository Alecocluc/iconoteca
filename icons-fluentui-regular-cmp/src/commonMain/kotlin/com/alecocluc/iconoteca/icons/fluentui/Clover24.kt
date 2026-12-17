package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Clover24: ImageVector
    get() {
        if (_Clover24 != null) {
            return _Clover24!!
        }
        _Clover24 = ImageVector.Builder(
            name = "Clover24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.75f, 2f)
                arcToRelative(4.75f, 4.75f, 0f, false, false, 0f, 9.5f)
                horizontalLineToRelative(4f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-4f)
                arcTo(4.75f, 4.75f, 0f, false, false, 6.75f, 2f)
                close()
                moveTo(3.5f, 6.75f)
                arcToRelative(3.25f, 3.25f, 0f, true, true, 6.5f, 0f)
                verticalLineTo(10f)
                horizontalLineTo(6.75f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3.5f, 6.75f)
                close()
                moveTo(6.75f, 22f)
                arcToRelative(4.75f, 4.75f, 0f, true, true, 0f, -9.5f)
                horizontalLineToRelative(4f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(4f)
                arcTo(4.75f, 4.75f, 0f, false, true, 6.75f, 22f)
                close()
                moveTo(3.5f, 17.25f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 6.5f, 0f)
                verticalLineTo(14f)
                horizontalLineTo(6.75f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, -3.25f, 3.25f)
                close()
                moveTo(22f, 6.75f)
                arcToRelative(4.75f, 4.75f, 0f, true, false, -9.5f, 0f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(4f)
                arcTo(4.75f, 4.75f, 0f, false, false, 22f, 6.75f)
                close()
                moveTo(17.25f, 3.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 0f, 6.5f)
                horizontalLineTo(14f)
                verticalLineTo(6.75f)
                curveToRelative(0f, -1.8f, 1.46f, -3.25f, 3.25f, -3.25f)
                close()
                moveToRelative(0f, 18.5f)
                arcToRelative(4.75f, 4.75f, 0f, true, false, 0f, -9.5f)
                horizontalLineToRelative(-4f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(4f)
                arcTo(4.75f, 4.75f, 0f, false, false, 17.25f, 22f)
                close()
                moveToRelative(3.25f, -4.75f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -6.5f, 0f)
                verticalLineTo(14f)
                horizontalLineToRelative(3.25f)
                curveToRelative(1.8f, 0f, 3.25f, 1.46f, 3.25f, 3.25f)
                close()
            }
        }.build()
        return _Clover24!!
    }

@Suppress("ObjectPropertyName")
private var _Clover24: ImageVector? = null

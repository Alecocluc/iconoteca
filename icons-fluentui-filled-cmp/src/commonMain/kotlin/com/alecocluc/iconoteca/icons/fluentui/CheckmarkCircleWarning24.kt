package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CheckmarkCircleWarning24: ImageVector
    get() {
        if (_CheckmarkCircleWarning24 != null) {
            return _CheckmarkCircleWarning24!!
        }
        _CheckmarkCircleWarning24 = ImageVector.Builder(
            name = "CheckmarkCircleWarning24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                arcToRelative(10f, 10f, 0f, false, true, 9.54f, 13f)
                lineToRelative(-0.8f, -1.62f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -4.47f, 0f)
                lineToRelative(-4f, 8f)
                curveToRelative(-0.1f, 0.2f, -0.17f, 0.41f, -0.21f, 0.62f)
                horizontalLineTo(12f)
                arcToRelative(10f, 10f, 0f, false, true, 0f, -20f)
                close()
                moveToRelative(3.22f, 6.97f)
                lineToRelative(-4.47f, 4.47f)
                lineToRelative(-1.97f, -1.97f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 1.06f)
                lineToRelative(2.5f, 2.5f)
                curveToRelative(0.3f, 0.3f, 0.77f, 0.3f, 1.06f, 0f)
                lineToRelative(5f, -5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, -1.06f)
                close()
                moveToRelative(1.94f, 4.86f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.69f, 0f)
                lineToRelative(4f, 8f)
                curveToRelative(0.5f, 1f, -0.23f, 2.17f, -1.35f, 2.17f)
                horizontalLineToRelative(-8f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.34f, -2.17f)
                lineToRelative(4f, -8f)
                close()
                moveTo(19f, 16.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-3f)
                close()
                moveToRelative(-0.5f, 5.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                close()
            }
        }.build()
        return _CheckmarkCircleWarning24!!
    }

@Suppress("ObjectPropertyName")
private var _CheckmarkCircleWarning24: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentArrowDownOff24: ImageVector
    get() {
        if (_DocumentArrowDownOff24 != null) {
            return _DocumentArrowDownOff24!!
        }
        _DocumentArrowDownOff24 = ImageVector.Builder(
            name = "DocumentArrowDownOff24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 12f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 0f, 11f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 0f, -11f)
                close()
                moveTo(2.22f, 2.22f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                lineToRelative(18.5f, 18.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 1.06f)
                lineToRelative(-0.92f, -0.92f)
                arcTo(2f, 2f, 0f, false, true, 18f, 22f)
                horizontalLineToRelative(-6.81f)
                arcTo(6.5f, 6.5f, 0f, false, false, 4f, 11.5f)
                verticalLineTo(5.06f)
                lineTo(2.22f, 3.28f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                close()
                moveTo(6.5f, 14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(4.8f)
                lineToRelative(-1.65f, -1.65f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(2.5f, 2.5f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(2.5f, -2.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, -0.7f)
                lineTo(7f, 19.29f)
                verticalLineTo(14.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
                moveToRelative(6.2f, -4.49f)
                curveToRelative(0.34f, 0.3f, 0.8f, 0.49f, 1.3f, 0.49f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(6.82f)
                lineToRelative(-7.3f, -7.3f)
                close()
                moveTo(12f, 8f)
                curveToRelative(0f, 0.5f, 0.18f, 0.95f, 0.49f, 1.3f)
                lineTo(5.3f, 2.12f)
                arcTo(2f, 2f, 0f, false, true, 6f, 2f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(6f)
                close()
                moveToRelative(7.5f, 0.5f)
                horizontalLineTo(14f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(2.5f)
                lineToRelative(6f, 6f)
                close()
            }
        }.build()
        return _DocumentArrowDownOff24!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentArrowDownOff24: ImageVector? = null

package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.RuleFolder: ImageVector
    get() {
        if (_RuleFolder != null) {
            return _RuleFolder!!
        }
        _RuleFolder = ImageVector.Builder(
            name = "RuleFolder",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveToRelative(11.17f, 8f)
                lineToRelative(-2f, -2f)
                horizontalLineTo(4f)
                verticalLineToRelative(12f)
                horizontalLineToRelative(16f)
                verticalLineTo(8f)
                horizontalLineToRelative(-8.83f)
                close()
                moveToRelative(-3.34f, 8f)
                lineTo(5f, 13.17f)
                lineToRelative(1.41f, -1.41f)
                lineToRelative(1.41f, 1.41f)
                lineToRelative(3.54f, -3.54f)
                lineToRelative(1.41f, 1.41f)
                lineTo(7.83f, 16f)
                close()
                moveTo(19f, 14.59f)
                lineTo(17.59f, 16f)
                lineTo(16f, 14.41f)
                lineTo(14.41f, 16f)
                lineTo(13f, 14.59f)
                lineTo(14.59f, 13f)
                lineTo(13f, 11.41f)
                lineTo(14.41f, 10f)
                lineTo(16f, 11.59f)
                lineTo(17.59f, 10f)
                lineTo(19f, 11.41f)
                lineTo(17.41f, 13f)
                lineTo(19f, 14.59f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.83f, 16f)
                lineTo(5f, 13.17f)
                lineToRelative(1.41f, -1.41f)
                lineToRelative(1.41f, 1.41f)
                lineToRelative(3.54f, -3.54f)
                lineToRelative(1.41f, 1.41f)
                lineTo(7.83f, 16f)
                close()
                moveToRelative(9.58f, -3f)
                lineTo(19f, 14.59f)
                lineTo(17.59f, 16f)
                lineTo(16f, 14.41f)
                lineTo(14.41f, 16f)
                lineTo(13f, 14.59f)
                lineTo(14.59f, 13f)
                lineTo(13f, 11.41f)
                lineTo(14.41f, 10f)
                lineTo(16f, 11.59f)
                lineTo(17.59f, 10f)
                lineTo(19f, 11.41f)
                lineTo(17.41f, 13f)
                close()
                moveTo(20f, 6f)
                horizontalLineToRelative(-8f)
                lineToRelative(-2f, -2f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -1.99f, 0.9f, -1.99f, 2f)
                lineTo(2f, 18f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(16f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(8f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(0f, 12f)
                horizontalLineTo(4f)
                verticalLineTo(6f)
                horizontalLineToRelative(5.17f)
                lineToRelative(2f, 2f)
                horizontalLineTo(20f)
                verticalLineToRelative(10f)
                close()
            }
        }.build()
        return _RuleFolder!!
    }

@Suppress("ObjectPropertyName")
private var _RuleFolder: ImageVector? = null

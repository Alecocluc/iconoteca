package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextCaseTitle24: ImageVector
    get() {
        if (_TextCaseTitle24 != null) {
            return _TextCaseTitle24!!
        }
        _TextCaseTitle24 = ImageVector.Builder(
            name = "TextCaseTitle24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.44f, 3.42f)
                arcToRelative(1f, 1f, 0f, false, false, -1.87f, -0.03f)
                lineToRelative(-6f, 15.5f)
                arcToRelative(1f, 1f, 0f, false, false, 1.86f, 0.72f)
                lineTo(3.83f, 16f)
                horizontalLineToRelative(6.96f)
                lineToRelative(1.27f, 3.58f)
                arcToRelative(1f, 1f, 0f, false, false, 1.88f, -0.66f)
                lineToRelative(-5.5f, -15.5f)
                close()
                moveTo(4.6f, 14f)
                lineToRelative(2.86f, -7.37f)
                lineTo(10.08f, 14f)
                horizontalLineTo(4.6f)
                close()
                moveTo(16f, 3f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(7.62f)
                curveToRelative(0.59f, -0.4f, 1.27f, -0.62f, 2f, -0.62f)
                curveToRelative(2.2f, 0f, 4f, 2.07f, 4f, 4.63f)
                curveToRelative(0f, 2.55f, -1.8f, 4.62f, -4f, 4.62f)
                curveToRelative(-0.75f, 0f, -1.46f, -0.24f, -2.06f, -0.66f)
                arcToRelative(1f, 1f, 0f, false, true, -1.94f, -0.34f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
                moveToRelative(3f, 15.25f)
                curveToRelative(0.84f, 0f, 2f, -0.9f, 2f, -2.63f)
                reflectiveCurveTo(19.84f, 13f, 19f, 13f)
                curveToRelative(-0.84f, 0f, -2f, 0.9f, -2f, 2.63f)
                reflectiveCurveToRelative(1.16f, 2.62f, 2f, 2.62f)
                close()
            }
        }.build()
        return _TextCaseTitle24!!
    }

@Suppress("ObjectPropertyName")
private var _TextCaseTitle24: ImageVector? = null

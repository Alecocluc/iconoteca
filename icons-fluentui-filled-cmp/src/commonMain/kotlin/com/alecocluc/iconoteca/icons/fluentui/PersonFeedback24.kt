package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonFeedback24: ImageVector
    get() {
        if (_PersonFeedback24 != null) {
            return _PersonFeedback24!!
        }
        _PersonFeedback24 = ImageVector.Builder(
            name = "PersonFeedback24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.77f, 12.4f)
                curveToRelative(0.15f, 0.07f, 0.32f, 0.1f, 0.48f, 0.1f)
                curveToRelative(0.33f, 0f, 0.64f, -0.13f, 0.88f, -0.36f)
                lineTo(18.31f, 10f)
                horizontalLineToRelative(0.94f)
                arcTo(2.75f, 2.75f, 0f, false, false, 22f, 7.25f)
                verticalLineToRelative(-2.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 19.25f, 2f)
                horizontalLineToRelative(-4.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 12f, 4.75f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 1.26f, 0.85f, 2.32f, 2f, 2.65f)
                verticalLineToRelative(1.35f)
                curveToRelative(0f, 0.5f, 0.31f, 0.95f, 0.77f, 1.15f)
                close()
                moveTo(8f, 13.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 0f, -7f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 0f, 7f)
                close()
                moveTo(8f, 22f)
                curveToRelative(-2.06f, 0f, -3.64f, -0.56f, -4.7f, -1.67f)
                curveToRelative(-1.34f, -1.4f, -1.3f, -3.17f, -1.3f, -3.36f)
                verticalLineToRelative(-0.01f)
                arcTo(2f, 2f, 0f, false, true, 4f, 15f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                curveToRelative(0f, 0.13f, 0.05f, 1.92f, -1.3f, 3.33f)
                curveTo(11.64f, 21.44f, 10.06f, 22f, 8f, 22f)
                close()
            }
        }.build()
        return _PersonFeedback24!!
    }

@Suppress("ObjectPropertyName")
private var _PersonFeedback24: ImageVector? = null

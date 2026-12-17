package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.PrivacyTip: ImageVector
    get() {
        if (_PrivacyTip != null) {
            return _PrivacyTip!!
        }
        _PrivacyTip = ImageVector.Builder(
            name = "PrivacyTip",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(12f, 3.19f)
                lineTo(5f, 6.3f)
                verticalLineTo(11f)
                curveToRelative(0f, 4.52f, 2.98f, 8.69f, 7f, 9.93f)
                curveToRelative(4.02f, -1.23f, 7f, -5.41f, 7f, -9.93f)
                verticalLineTo(6.3f)
                lineToRelative(-7f, -3.11f)
                close()
                moveTo(13f, 17f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(6f)
                close()
                moveToRelative(0f, -8f)
                horizontalLineToRelative(-2f)
                verticalLineTo(7f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(12f, 3.19f)
                lineToRelative(7f, 3.11f)
                verticalLineTo(11f)
                curveToRelative(0f, 4.52f, -2.98f, 8.69f, -7f, 9.93f)
                curveToRelative(-4.02f, -1.24f, -7f, -5.41f, -7f, -9.93f)
                verticalLineTo(6.3f)
                lineToRelative(7f, -3.11f)
                moveTo(12f, 1f)
                lineTo(3f, 5f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 5.55f, 3.84f, 10.74f, 9f, 12f)
                curveToRelative(5.16f, -1.26f, 9f, -6.45f, 9f, -12f)
                verticalLineTo(5f)
                lineToRelative(-9f, -4f)
                close()
                moveToRelative(-1f, 6f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-2f)
                verticalLineTo(7f)
                close()
                moveToRelative(0f, 4f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-6f)
                close()
            }
        }.build()
        return _PrivacyTip!!
    }

@Suppress("ObjectPropertyName")
private var _PrivacyTip: ImageVector? = null
